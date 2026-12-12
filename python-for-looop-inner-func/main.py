funcs = []

for i in range(10):
  def inner_func():
    print(i)
  funcs.append(inner_func)

print(i)

for func in funcs:
  func()