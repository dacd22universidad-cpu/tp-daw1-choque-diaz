@Autowired
    private EntradaRepository entradaRepository; // Agregá esto arriba junto al EventoRepository

    @DeleteMapping("/{id}")
    public ResponseEntity<?> borrarEvento(@PathVariable Long id) {
        long entradasVendidas = entradaRepository.countByEventoId(id); // Usa el método viejo o countEntradasActivas
        if (entradasVendidas > 0) {
            // El PDF pide devolver status 409 (Conflict) para reglas de negocio
            return ResponseEntity.status(409).body("No se puede borrar un evento que ya tiene entradas.");
        }
        eventoRepository.deleteById(id);
        return ResponseEntity.noContent().build(); // Devuelve 204 como pide el PDF
    }