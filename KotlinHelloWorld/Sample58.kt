data class Customer(
    val name: String,
    val email: String,
    val phone: String,
    val registered: Boolean,
    val active: Boolean
    //val lastLogin: String = "",
    //val lastPurchase: String = "",
   // val totalPurchases: Int = 0,
   // val totalSpent: Double = 0.0,
   // val loyaltyPoints: Int = 0,
   // val membershipLevel: String = "",
   // val preferredPaymentMethod: String = "",
   // val shippingAddress: String = "",
   // val billingAddress: String = "",
  //  val wishlistItems: List<String> = emptyList(),
  //  val cartItems: List<String> = emptyList(),
  //  val reviewsWritten: List<String> = emptyList(),
  //  val referralCode: String = "",
  //  val referredFriends: List<String> = emptyList(),
  //  val subscriptionStatus: String = "",
 //   val subscriptionStartDate: String = "",
  //  val subscriptionEndDate: String = "",
  //  val subscriptionType: String = "",
  //  val subscriptionPrice: Double = 0.0,
  //  val subscriptionRenewalDate: String = "",
  //  val subscriptionCancellationDate: String = "",
  //  val subscriptionCancellationReason: String = "",
  //  val subscriptionAutoRenewalEnabled: Boolean = false,
   // val subscriptionTrialPeriodEndDate: String = "",
  //  val subscriptionTrialPeriodRemainingDays: Int = 0,
  //  val subscriptionTrialPeriodUsedDays: Int = 0,
   // val subscriptionTrialPeriodTotalDays: Int = 0,
  //  val subscriptionTrialPeriodIsActive: Boolean = false
)
fun main() {
    val customer1 = Customer(
        name = "Alice in Wonderland",
        email = "john.doe@example.com",
        phone = "123-456-7890",
        registered = false,
        active = false)
        val customer2 = Customer(
        name = "Jaalie Smith",
        email = "jane.smith@example.com",
        phone = "098-765-4321",
        registered = true,
        active = true)
        val customer3 = Customer(
        name = "Raghuram Rajan",
        email = "alice.johnson@example.com",
        phone = "555-7755",
        registered = true,
        active = false)
        
        val customersList = mutableListOf(customer1, customer2, customer3)
        
        val customer4 = Customer(
        name = "Millie Bobby Brown",
        email = "millie.bobby@example.com",
        phone = "111-222-3333",
        registered = true,
        active = true)
           val customer5 = Customer(
        name = "The chesire cat",
        email = "chesirecat@example.com",
        phone = "111-222-3333",
        registered = true,
        active = true)
        val customer6 = Customer(
        name = "jaberwacky",
        email = "jaberwacky@example.com",
        phone = "111-222-3333",
        registered = true,
        active = true)
        
         val customer7 = Customer(
        name = "the mad hatter",
        email = "themadhatter@example.com",
        phone = "111-222-3333",
        registered = true,
        active = true)
        
        
         val customer8 = Customer(
        name = "the red queen",
        email = "theredqueen@example.com",
        phone = "111-222-3333",
        registered = true,
        active = true)
        customersList.add(customer4)
        customersList.add(customer5)
        customersList.add(customer6)
        customersList.add(customer7)
        
    println("Customer 1: $customer1")
    println("Customer 2: $customer2")
    println("Customer 3: $customer3")
    println("Customer 4: $customer4")
    println("Customer 5: $customer5")
    println("Customers List: $customersList")
    //the order of the elements are not towards any living or non living beings 
    //being pointed at
    //,its purely random
    
}