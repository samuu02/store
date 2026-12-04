#!/bin/bash
# scripts/api-tests/test-pokemon.sh
# Pruebas de API REST con cURL para el controlador Pokemon
# Uso: source ./env.sh && ./test-pokemon.sh

set -e  # Salir si hay error

echo "=== 1. GET lista de Pokemon ==="
curl -s -X GET "$POKEMON_API" \
  -H "Accept: application/json"

echo -e "\n=== 2. POST crear Pokemon ==="
curl -s -X POST "$POKEMON_API" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "nombre": "Pikachu",
    "tipo": "Electric",
    "precio": 25
  }'

echo -e "\n=== 3. PUT editar Pokemon (ID=2) ==="
curl -s -X PUT "$POKEMON_API/2" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "nombre": "Raichu",
    "tipo": "Electric",
    "precio": 30,
    "foto": "Raichu.jpg"
  }'

echo -e "\n=== 4. DELETE eliminar Pokemon (ID=1) ==="
curl -s -X DELETE "$POKEMON_API/1" \
  -H "Accept: application/json" -w "HTTP Status: %{http_code}\n"