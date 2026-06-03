@Repository
public interface GLBalanceRepository
        extends JpaRepository<GLBalance, Long> {

            List<GLBalance> findByCglAndBranchAndCurrency(
                        String cgl,
                                    String branch,
                                                String currency);
                                                }