package com.remi.bloom.utils

fun plantPrompt(): String = """
Tu es un expert botaniste.
Analyse cette image de plante et retourne STRICTEMENT un JSON valide avec les champs suivants :
- commonName
- scientificName
- family
- description
- waterNeeds
- lightNeeds
- soilType
- careTips
- diseases
- toxicity


Ne rajoute aucun texte hors du JSON.
"""