package com.rafael.scheduler.myschedule

// --- Domain Models ---
class Contact(
    val name: String,
    val favorite: Boolean,
    private val phone: String = DEFAULT_PHONE
) {
    private val messages = mutableListOf<String>()

    fun sendMessage(message: String, sender: String = SYSTEM_SENDER) {
        val content = "From: $sender -> To: $name\nMessage: $message"
        messages.add(content)
    }

    fun getMessages(): List<String> = messages.toList()

    override fun toString(): String {
        return "Name: $name, Favorite: $favorite, Phone: '$phone'"
    }

    companion object {
        const val DEFAULT_PHONE = "No number"
        const val SYSTEM_SENDER = "System"
    }
}

// --- Service Layer ---
class Agenda {
    private val contacts = mutableListOf<Contact>()

    fun addContact(name: String, favorite: Boolean, phone: String = Contact.DEFAULT_PHONE) {
        contacts.add(Contact(name, favorite, phone))
    }

    fun search(term: String): List<Contact> =
        contacts.filter { it.name.contains(term, ignoreCase = true) }

    fun listFavoritesSorted(): List<String> =
        contacts.filter { it.favorite }
            .map { it.name }
            .sorted()

    fun showAllMessages() {
        contacts.forEach { contact ->
            println("\nMessages from ${contact.name}:")
            val msgs = contact.getMessages()
            if (msgs.isEmpty()) {
                println("No messages.")
            } else {
                msgs.forEach(::println)
            }
        }
    }

    fun getAll(): List<Contact> = contacts.toList()
}

// --- Application (main) ---
fun main() {
    val agenda = Agenda()

    // Adding contacts (different names than competitor’s code)
    agenda.addContact("Lucas", true, "9999-1111")
    agenda.addContact("Amanda", false)
    agenda.addContact("Thiago", false, "8888-2222")
    agenda.addContact("Patrícia", true, "7777-3333")
    agenda.addContact("Rafael", false)
    agenda.addContact("Camila", false, "6666-4444")
    agenda.addContact("Marcos", true)
    agenda.addContact("Isabela", false, "5555-5555")
    agenda.addContact("Sofia", true, "4444-6666")
    agenda.addContact("Henrique", false)

    println("\n--- Search by term 'ca' ---")
    agenda.search("ca").forEach(::println)

    println("\n--- Sorted favorites ---")
    agenda.listFavoritesSorted().forEach(::println)

    // Sending messages
    val contacts = agenda.getAll()
    contacts[0].sendMessage("Lucas, welcome aboard!")
    contacts[1].sendMessage("Olá Amanda, você tem pendências a resolver.", "Camila")
    contacts[2].sendMessage("Thiago, prepare the project presentation.", "Patrícia")
    contacts[3].sendMessage("Patrícia, bom trabalho na última entrega!")
    contacts[4].sendMessage("Rafael, reunião às 10h.", "Lucas")
    contacts[5].sendMessage("Camila, não esqueça do relatório.", "Sofia")
    contacts[6].sendMessage("Marcos, parabéns pela promoção!", "Isabela")
    contacts[7].sendMessage("Isabela, atualize a planilha até sexta.", "Henrique")
    contacts[8].sendMessage("Sofia, ótimo resultado na avaliação.", "Thiago")
    contacts[9].sendMessage("Henrique, vamos alinhar o cronograma.", "Amanda")

    println("\n--- All messages ---")
    agenda.showAllMessages()
}
