@Service
@RequiredArgsConstructor
public class GLBalanceServiceImpl
        implements GLBalanceService {

            private final GLBalanceRepository repository;

                @Override
                    public List<SearchResponseDTO> search(
                                SearchRequestDTO request) {

                                        List<GLBalance> records =
                                                        repository.findByCglAndBranchAndCurrency(
                                                                                request.getCgl(),
                                                                                                        request.getBranch(),
                                                                                                                                request.getCurrency());

                                                                                                                                        return records.stream()
                                                                                                                                                        .map(r -> new SearchResponseDTO(
                                                                                                                                                                                r.getId(),
                                                                                                                                                                                                        r.getCgl(),
                                                                                                                                                                                                                                r.getBranch(),
                                                                                                                                                                                                                                                        r.getCurrency(),
                                                                                                                                                                                                                                                                                r.getBalance()))
                                                                                                                                                                                                                                                                                                .toList();
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    }