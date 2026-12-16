class Test {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant(new int[]{1, 3, 4, 2, 5});
        System.out.println(restaurant.toString());
        restaurant.bringPerson(2);
        System.out.println(restaurant.toString());
        restaurant.bringPerson(10);
        System.out.println(restaurant.toString());
        restaurant.bringCompany(3, 2);
        System.out.println(restaurant.toString());
        restaurant.bringCompany(4, 10);
        System.out.println(restaurant.toString());
        restaurant.bringAvailable(6);
        System.out.println(restaurant.toString());
        restaurant.bringAvailable(2);
        System.out.println(restaurant.toString());
        restaurant.bringEfficiently(2);
        System.out.println(restaurant.toString());
        restaurant.bringEfficiently(10);
        System.out.println(restaurant.toString());
        for (int i = 1; i <= 5; i++)
            restaurant.clearTable(i);
        System.out.println(restaurant.toString());
        restaurant.bringCompanyNearby(5);
        System.out.println(restaurant.toString());
        for (int i = 1; i <= 5; i++)
            restaurant.clearTable(i);
        System.out.println(restaurant.toString());
        restaurant.bringEfficientlyNearby(9);
        System.out.println(restaurant.toString());
    }
}