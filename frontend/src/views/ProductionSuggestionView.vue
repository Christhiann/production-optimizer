<script setup>
import { ref } from 'vue'
import { getSuggestions, getCompositions } from '../services/api'
import '../assets/style.css'


const suggestions = ref([])
const conflicts = ref([])
const loading = ref(false)


async function calculate() {
  loading.value = true

  const sug = await getSuggestions()
  const comps = await getCompositions()

  suggestions.value = sug
  conflicts.value = groupConflicts(comps)

  loading.value = false
}

function groupConflicts(compositions) {
  const map = {}

  compositions.forEach(comp => {
    const rmName = comp.rawMaterial?.name
    const productName = comp.product?.name

    if (!map[rmName]) {
      map[rmName] = []
    }

    map[rmName].push(productName)
  })

  return Object.entries(map)
    .filter(([_, products]) => products.length > 1)
    .map(([rawMaterial, products]) => ({
      rawMaterial,
      products
    }))
}

</script>

<template>
  <div class="wrapper">
    <h1 class="title">🏭 Production Optimizer</h1>

    <button class="btn" @click="calculate">
      {{ loading ? "Calculando..." : "Calcular Melhor Produção" }}
    </button>

    <!-- Sugestões -->
    <div v-if="suggestions.length" class="section">
      <h2>📦 Sugestão de Produção</h2>

      <div class="cards">
        <div v-for="item in suggestions" :key="item.productCode" class="card">
          <h3>{{ item.productName }}</h3>
          <p>Code: {{ item.productCode }}</p>
          <p>Quantidade: {{ item.quantityToProduce }}</p>
          <p class="value">Total: R$ {{ item.totalValue }}</p>
        </div>
      </div>
    </div>

    <!-- Conflitos -->
    <div v-if="conflicts.length" class="section">
      <h2>🔁 Produtos com mesma Matéria-Prima</h2>

      <div class="cards">
        <div v-for="conflict in conflicts" :key="conflict.rawMaterial" class="conflict-card">
          <h3>{{ conflict.rawMaterial }}</h3>
          <ul>
            <li v-for="prod in conflict.products" :key="prod">
              {{ prod }}
            </li>
          </ul>
        </div>
      </div>
    </div>
  </div>
</template>
