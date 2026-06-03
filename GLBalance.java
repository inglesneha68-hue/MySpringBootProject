@Entity
@Table(name = "gl_balance")
public class GLBalance {

    @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
            private Long id;

                private String cgl;
                    private String branch;
                        private String currency;
                            private Double balance;

                                // getters and setters
                                }