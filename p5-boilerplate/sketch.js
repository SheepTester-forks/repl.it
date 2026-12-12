class Particle {
  acceleration = createVector(0, 0)
  velocity = createVector(0, 0)
  // set random color for particle
  color = color(random(0, 255), random(0, 255), random(0, 255), 100)

  constructor (x, y, mass) {
    this.position = createVector(x, y)
    this.mass = mass

    // size = (mass / π) ** 0.5
    this.size = Math.sqrt(this.mass / PI) * SCALE
  }

  draw () {
    // Remove outline
    noStroke()
    // Set fill to particles color
    fill(this.color)
    // Draw particle
    image(img, this.position.x, this.position.y, this.size, this.size)
    rect(this.position.x, this.position.y, this.size, this.size)
  }

  applyForce (force) {
    this.acceleration.add(p5.Vector.div(force, this.mass))
  }

  physics (particle) {
    // Don't apply to self
    if (this === particle) return

    // mass1 * mass2
    const mass = this.mass * particle.mass
    // size1 + size2
    const size = this.size + particle.size
    // Distance between particles
    const distance = this.position.dist(particle.position)

    // Don't apply if particles are touching
    if (distance <= size) return

    // force = G * mass1 * mass2 / distance ** 2
    const force = p5.Vector.sub(this.position, particle.position)
      .setMag(G * mass  / (distance ** 2))

    // Apply the force
    particle.applyForce(force)
  }

  update () {
    const deltaVelocity = p5.Vector.mult(this.acceleration, deltaTime)

    this.velocity.set(this.velocity.add(deltaVelocity))

    this.position.set(this.position.add(p5.Vector.mult(this.velocity, deltaTime)))

    this.acceleration.set(0, 0)
  }
}

// Constants
const G = 6.67e-11
const SCALE = 0.002

// Array to store particles
let particles = []

function setup() {
  createCanvas(400, 400)

  // Loop and create each particles
  for (let i = 0; i < 10; i++) {
    const x = random(0, width)
    const y = random(0, height)
    const mass = random(2e8, 1e9)

    // Add the new particle to the list
    particles.push(new Particle(x, y, mass))
  }
}

let img

function preload () {
  img = loadImage('https://i.imgflip.com/db5xf.jpg')
}

function draw() {
  background(51, 51, 51)

  // Loop all particles twice
  for (const particleA of particles) {
    for (const particleB of particles) {
      if (particleA !== particleB) {
        particleA.physics(particleB)
      }
    }
  }

  // Loop particles again
  for (const particle of particles) {
    // Update the particle with the new acceleration and velocity
    particle.update()
    // Draw the particle on the canvas
    particle.draw()
  }

  if (start) {
    stroke(255)
    line(start.x, start.y, mouseX, mouseY)
  }
}

let start = null

function mousePressed () {
  start = { x: mouseX, y: mouseY }
}

function mouseReleased () {
  const mass = random(2e8, 1e9)
  const particle = new Particle(start.x, start.y, mass)
  particle.position.x -= particle.size / 2
  particle.position.y -= particle.size / 2

  // Add the new particle to the list
  particles.push(particle)

  particle.velocity.x = (mouseX - start.x) / 1000
  particle.velocity.y = (mouseY - start.y) / 1000

  start = null
}