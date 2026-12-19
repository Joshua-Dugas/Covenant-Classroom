
<script setup lang="ts">
import { ref } from 'vue'

interface TestResponse {
  message: string
  timestamp: string
  success: boolean
}

const response = ref<TestResponse | null>(null)
const loading = ref(false)
const error = ref<string | null>(null)

const testBackend = async () => {
  loading.value = true
  error.value = null
  response.value = null

  try {
    const result = await fetch('http://localhost:8080/api/test')

    if (!result.ok) {
      throw new Error(`HTTP Error: ${result.status}`)
    }

    response.value = await result.json()

  } catch (err) {
    error.value = err instanceof Error
      ? err.message
      : 'Unable to connect to backend'

  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="backend-test">
    <h2>Backend Connection Test</h2>

    <button @click="testBackend" :disabled="loading">
      {{ loading ? 'Testing...' : 'Test Backend Connection' }}
    </button>

    <div v-if="response">
      <h3>Response Received!</h3>

      <p><strong>Status:</strong>
        {{ response.success ? 'Success' : 'Failed' }}
      </p>

      <p><strong>Message:</strong> {{ response.message }}</p>

      <p><strong>Timestamp:</strong> {{ response.timestamp }}</p>
    </div>

    <div v-if="error">
      <h3>Connection Failed</h3>
      <p>{{ error }}</p>
    </div>
  </div>
</template>
