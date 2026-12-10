package seminar.task03

data class Item(val name: String, val category: String?)
data class Order(val customer: String, val items: List<Item>)

fun allItems(orders: List<Order>): List<Item> {
    val result = orders
        .flatMap { it.items}
    return result
}

fun itemsByCategory(orders: List<Order>): Map<String, List<Item>> {
    val result = orders
        .flatMap { it.items }
        .groupBy { it.category ?: "Без категории" }
    return result
}
