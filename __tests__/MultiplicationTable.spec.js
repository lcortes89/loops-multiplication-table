import { describe, it, expect, vi, afterEach } from 'vitest'
import { MultiplicationTable } from '../src/MultiplicationTable.js'

describe('MultiplicationTable', () => {
  afterEach(() => {
    vi.restoreAllMocks()
  })

  it('crea una instancia correctamente cuando recibe un número entero', () => {
    const table = new MultiplicationTable(5)
    expect(table.number).toBe(5)
  })

  it('lanza un error si el valor no es un número', () => {
    expect(() => new MultiplicationTable('5')).toThrow(TypeError)
  })

  it('lanza un error si el valor es un número decimal', () => {
    expect(() => new MultiplicationTable(5.5)).toThrow(TypeError)
  })

  it('genera un array con 10 líneas', () => {
    const table = new MultiplicationTable(5)
    const lines = table.generate()
    expect(lines).toHaveLength(10)
  })

  it('genera la tabla del 5 con el formato y resultados correctos', () => {
    const table = new MultiplicationTable(5)
    const lines = table.generate()

    expect(lines).toEqual([
      '5 x 1 = 5',
      '5 x 2 = 10',
      '5 x 3 = 15',
      '5 x 4 = 20',
      '5 x 5 = 25',
      '5 x 6 = 30',
      '5 x 7 = 35',
      '5 x 8 = 40',
      '5 x 9 = 45',
      '5 x 10 = 50',
    ])
  })

  it('funciona correctamente con números negativos', () => {
    const table = new MultiplicationTable(-3)
    const lines = table.generate()

    expect(lines[0]).toBe('-3 x 1 = -3')
    expect(lines[9]).toBe('-3 x 10 = -30')
  })

  it('funciona correctamente con el cero', () => {
    const table = new MultiplicationTable(0)
    const lines = table.generate()

    expect(lines.every((line) => line.endsWith('= 0'))).toBe(true)
  })

  it('getLine devuelve la línea correcta para un multiplicador dado', () => {
    const table = new MultiplicationTable(7)
    expect(table.getLine(3)).toBe('7 x 3 = 21')
  })

  it('print() imprime las 10 líneas en consola', () => {
    const consoleSpy = vi.spyOn(console, 'log').mockImplementation(() => {})
    const table = new MultiplicationTable(2)

    table.print()

    expect(consoleSpy).toHaveBeenCalledTimes(10)
    expect(consoleSpy).toHaveBeenNthCalledWith(1, '2 x 1 = 2')
    expect(consoleSpy).toHaveBeenNthCalledWith(10, '2 x 10 = 20')
  })
})