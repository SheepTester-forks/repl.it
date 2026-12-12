fn main() {
  let a: f32 = 0.0;
  let b: f32 = 0.0;
  let nan: f32 = a / b;
  println!(nan == nan);
}
