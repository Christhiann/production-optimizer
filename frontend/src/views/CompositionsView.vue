<script setup>
import { ref, onMounted } from 'vue'
import { getCompositions, createComposition } from '../services/api'

const compositions = ref([])

async function loadData() {
  compositions.value = await getCompositions()
}

async function addTestComposition() {
  await createComposition({
    quantityRequired: 5,
  product: { id: 1 },
  rawMaterial: { id: 2 }
  })
  loadData()
}

onMounted(() => {
  loadData()
})
</script>

<template>
  <div>
    <h2>Lista de Compositions</h2>

    <button @click="addTestComposition">
      Criar Composição Teste
    </button>

    <ul>
      <li v-for="item in compositions" :key="item.id">
  {{ item.product?.name }} - 
  {{ item.rawMaterial?.name }} - 
  {{ item.quantityRequired }}
</li>
    </ul>
  </div>
</template>