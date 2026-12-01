package my.lspmi.usk

/** Matches valid lowercase alphanumeric usernames (3 to 15 chars, `-` and `_` allowed). */
val USERNAME_REGEX = """^[a-z0-9_-]{3,15}$""".toRegex()

/** Matches domestic and international phone numbers (10 to 15 digits, optional `+` and separators). */
val PHONE_REGEX = """^[\+]?[(]?[0-9]{2,4}[)]?[-\s\.]?[0-9]{3,4}[-\s\.]?[0-9]{4,7}$""".toRegex()
