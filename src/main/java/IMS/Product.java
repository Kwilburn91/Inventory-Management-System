package IMS;
import java.math.BigDecimal;

/**
 * Represents an individual inventory product and its associated information.
 *
 * <p>Stores the identifier, name, category, supplier, quantity, and unit price.
 * Uses {@link ProductValidator} to validate fields before storing them.
 * {@link DatabaseManager} persists and retrieves product records, and
 * {@link java.math.BigDecimal} represents monetary values.</p>
 *
 * <p>Course: CEN 3024 - Software Development 1<br>
 * Class: Product</p>
 *
 * @author Kelly Wilburn
 * @since November 16, 2026
 * @see ProductValidator
 * @see DatabaseManager
 */
public class Product {

    /**
     * The validated seven-digit identifier of the product.
     */
    private String productId;

    /**
     * The validated name of the inventory product.
     */
    private String productName;

    /**
     * The validated product category, containing at least one letter.
     */
    private String category;

    /**
     * The validated supplier name, containing at least one letter.
     */
    private String supplier;

    /**
     * The nonnegative number of units in stock.
     */
    private int unitQuantity;

    /**
     * The nonnegative monetary price per unit.
     */
    private BigDecimal unitPrice;

    /**
     * Creates a product and validates all supplied inventory fields before storing them.
     * @param productId seven-digit product identifier
     * @param productName name of the inventory product
     * @param category product category, containing at least one letter
     * @param supplier supplier name, containing at least one letter
     * @param unitQuantity nonnegative number of units in stock
     * @param unitPrice nonnegative price per unit
     * @throws IllegalArgumentException if any supplied field fails validation
     */
    public Product(

            String productId,

            String productName,

            String category,

            String supplier,

            int unitQuantity,

            BigDecimal unitPrice) {

        ProductValidator validator =

                new ProductValidator();

        this.productId =

                validator.validateProductId(

                        productId);

        this.productName =

                validator.validateText(

                        productName,

                        "IMS.Product name");

        this.category =

                validator.validateCategory(category);

        this.supplier =

                validator.validateSupplier(supplier);

        this.unitQuantity =

                validator.validateQuantity(

                        unitQuantity);

        this.unitPrice =

                validator.validatePrice(

                        unitPrice);

    }

    /**
     * Validates and updates the product identifier.
     * @param productId seven-digit product identifier
     * @throws IllegalArgumentException if any supplied field fails validation
     */
    public void setProductId(

            String productId) {

        ProductValidator validator =

                new ProductValidator();

        this.productId =

                validator.validateProductId(

                        productId);

    }

    /**
     * Validates and updates the product name.
     * @param productName name of the inventory product
     * @throws IllegalArgumentException if any supplied field fails validation
     */
    public void setProductName(

            String productName) {

        ProductValidator validator =

                new ProductValidator();

        this.productName =

                validator.validateText(

                        productName,

                        "IMS.Product name");

    }

    /**
     * Validates and updates the category.
     * @param category product category, containing at least one letter
     * @throws IllegalArgumentException if any supplied field fails validation
     */
    public void setCategory(

            String category) {

        ProductValidator validator =

                new ProductValidator();

        this.category =

                validator.validateCategory(category);

    }

    /**
     * Validates and updates the supplier name.
     * @param supplier supplier name, containing at least one letter
     * @throws IllegalArgumentException if any supplied field fails validation
     */
    public void setSupplier(

            String supplier) {

        ProductValidator validator =

                new ProductValidator();

        this.supplier =

                validator.validateSupplier(supplier);

    }

    /**
     * Validates and updates the quantity in stock.
     * @param unitQuantity nonnegative number of units in stock
     * @throws IllegalArgumentException if any supplied field fails validation
     */
    public void setUnitQuantity(

            int unitQuantity) {

        ProductValidator validator =

                new ProductValidator();

        this.unitQuantity =

                validator.validateQuantity(

                        unitQuantity);

    }

    /**
     * Validates and updates the unit price.
     * @param unitPrice nonnegative price per unit
     * @throws IllegalArgumentException if any supplied field fails validation
     */
    public void setUnitPrice(

            BigDecimal unitPrice) {

        ProductValidator validator =

                new ProductValidator();

        this.unitPrice =

                validator.validatePrice(

                        unitPrice);

    }

    /**
     * Returns the stored product identifier.
     * @return current product identifier
     */
    public String getProductId() {

        return productId;

    }

    /**
     * Returns the stored product name.
     * @return current product name
     */
    public String getProductName() {

        return productName;

    }

    /**
     * Returns the stored category.
     * @return current category
     */
    public String getCategory() {

        return category;

    }

    /**
     * Returns the stored supplier name.
     * @return current supplier name
     */
    public String getSupplier() {

        return supplier;

    }

    /**
     * Returns the stored quantity in stock.
     * @return current quantity in stock
     */
    public int getUnitQuantity() {

        return unitQuantity;

    }

    /**
     * Returns the stored unit price.
     * @return current unit price
     */
    public BigDecimal getUnitPrice() {

        return unitPrice;

    }

}
