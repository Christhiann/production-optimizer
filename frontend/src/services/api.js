const API_URL = "http://localhost:8080"

export async function getCompositions() {
  const response = await fetch(`${API_URL}/compositions`)
  return response.json()
}

export async function getSuggestions() {
  const response = await fetch(`${API_URL}/suggestions`)
  
  if (!response.ok) {
    throw new Error("Erro ao buscar sugestões")
  }

  return response.json()
}

export async function createComposition(data) {
  console.log("ENVIANDO:", data)

  const response = await fetch(`${API_URL}/compositions`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(data)
  })

  if (!response.ok) {
    const text = await response.text()
    throw new Error(text)
  }

  return response.json()
}