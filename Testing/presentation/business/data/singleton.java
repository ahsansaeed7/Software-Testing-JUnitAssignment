@Test
public void testDatabaseSingleton() {
    DatabaseConnection instance1 = DatabaseConnection.getInstance();
    DatabaseConnection instance2 = DatabaseConnection.getInstance();
    assertSame("Both instances must be the same object", instance1, instance2);
}