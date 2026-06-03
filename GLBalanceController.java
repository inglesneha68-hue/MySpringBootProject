@RestController
@RequestMapping("/api/gl")
@RequiredArgsConstructor
public class GLBalanceController {

    private final GLBalanceService service;

        @PostMapping("/search")
            public ResponseEntity<List<SearchResponseDTO>>
                        search(@RequestBody SearchRequestDTO request) {

                                return ResponseEntity.ok(
                                                service.search(request));
                                                    }
                                                    }