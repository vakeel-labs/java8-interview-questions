package model;

/**
 * Shared Transaction model used in Q42_TransactionSumByCategory.
 *
 * Fields  :  id, category, amount
 */
public class Transaction {

    private int    id;
    private String category;
    private int    amount;

    // ── Constructors ──────────────────────────────────────────────────────────

    public Transaction() {}

    public Transaction(int id, String category, int amount) {
        this.id       = id;
        this.category = category;
        this.amount   = amount;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public int    getId()                    { return id; }
    public void   setId(int id)              { this.id = id; }

    public String getCategory()              { return category; }
    public void   setCategory(String cat)    { this.category = cat; }

    public int    getAmount()                { return amount; }
    public void   setAmount(int amount)      { this.amount = amount; }

    // ── toString ──────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return "Transaction{id=" + id +
               ", category='" + category + '\'' +
               ", amount=" + amount + '}';
    }
}
