class StringUtility {

    String reverse(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    boolean isPalindrome(String str) {
        return str.equals(
            new StringBuilder(str).reverse().toString()
        );
    }

    boolean isEmpty(String str) {
        return str.isEmpty();
    }
}
