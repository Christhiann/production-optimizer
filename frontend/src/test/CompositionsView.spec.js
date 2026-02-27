import { mount } from '@vue/test-utils'
import { describe, it, expect, vi } from 'vitest'
import CompositionsView from '../views/CompositionsView.vue'
import * as api from '../services/api'

vi.spyOn(api, 'getCompositions').mockResolvedValue([
  {
    id: 1,
    product: { name: 'Product A' },
    rawMaterial: { name: 'Iron' },
    quantityRequired: 10
  }
])

describe('CompositionsView', () => {

  it('carrega dados da API', async () => {
    const wrapper = mount(CompositionsView)

    // espera renderizar
    await new Promise(resolve => setTimeout(resolve))

    expect(wrapper.text()).toContain('Product A')
  })

})