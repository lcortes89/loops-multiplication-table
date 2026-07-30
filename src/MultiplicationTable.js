export class MultiplicationTable {
  constructor(number) {
    if (typeof number !== 'number' || !Number.isInteger(number)) {
      throw new TypeError('El número debe ser un entero.')
    }

    this.number = number
  }

  generate() {
    const lines = []

    for (let i = 1; i <= 10; i++) {
      lines.push(this.getLine(i))
    }

    return lines
  }

  getLine(i) {
    const result = this.number * i
    return `${this.number} x ${i} = ${result}`
  }

  print() {
    this.generate().forEach((line) => console.log(line))
  }
}