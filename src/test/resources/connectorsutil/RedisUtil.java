package utils;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

public class RedisUtil {

    private static final String HOST = "localhost";
    private static final int PORT = 6379;
    private static final String USERNAME = null;
    private static final String PASSWORD = "toor";
    private static JedisPool pool = new JedisPool(HOST, PORT, USERNAME, PASSWORD);

    public static void initializeORSeedLoginData() {
        try (Jedis jedis = pool.getResource()) {
            String keyToCheck = "login:testcase:1";
            if (!jedis.exists(keyToCheck)) {
                System.out.println("[RedisUtil] Seeding login data...");
                String[][] data = {
                        {"", "", "false"},
                        {"deyren.saud@dropmeon.com", "mbbxk5H45&|5", "true"}
                };

                for (int i = 0; i < data.length; i++) {
                    String key = "login:testcase:" + (i + 1);
                    jedis.hset(key, "email", data[i][0]);
                    jedis.hset(key, "password", data[i][1]);
                    jedis.hset(key, "expected", data[i][2]);
                }

                System.out.println("[RedisUtil] Successfully seeded 2 login records into Redis!");
            } else {
                System.out.println("[RedisUtil] Login data already exists. Skipping seeding.");
            }
        }
    }

    public static Object[][] getAllLoginData() {
        try (Jedis jedis = pool.getResource()) {
            var keys = jedis.keys("login:testcase:*");
            var sortedKeys = keys.stream()
                    .sorted()
                    .toList();

            Object[][] result = new Object[sortedKeys.size()][3];

            int index = 0;
            for (String key : sortedKeys) {
                String email = jedis.hget(key, "email");
                String pass  = jedis.hget(key, "password");
                boolean expected = Boolean.parseBoolean(jedis.hget(key, "expected"));

                result[index++] = new Object[]{email, pass, expected};
            }
            return result;
        }
    }

    public static void initializeORSeedSearchData() {
        try (Jedis jedis = pool.getResource()) {
            String keyToCheck = "search:testdata:1";
            if (!jedis.exists(keyToCheck)) {
                System.out.println("[RedisUtil] Seeding search data...");
                String[][] data = {
                        {"Engineering", "true"},
                        {"Gaming", "true"}
                };

                for (int i = 0; i < data.length; i++) {
                    String key = "search:testdata:" + (i + 1);
                    jedis.hset(key, "searchTerm", data[i][0]);
                    jedis.hset(key, "expected", data[i][1]);
                }

                System.out.println("[RedisUtil] Successfully seeded 2 search records into Redis!");
            } else {
                System.out.println("[RedisUtil] Search data already exists. Skipping seeding.");
            }
        }
    }

    public static Object[][] getAllSearchData() {
        try (Jedis jedis = pool.getResource()) {
            var keys = jedis.keys("search:testdata:*");
            var sortedKeys = keys.stream()
                    .sorted()
                    .toList();

            Object[][] result = new Object[sortedKeys.size()][2];

            int index = 0;
            for (String key : sortedKeys) {
                String searchTerm = jedis.hget(key, "searchTerm");
                boolean expected = Boolean.parseBoolean(jedis.hget(key, "expected"));

                result[index++] = new Object[]{searchTerm, expected};
            }
            return result;
        }
    }

    // Optional: clear all test data (useful for cleanup)
//    public static void clearAllTestData() {
//        try (Jedis jedis = pool.getResource()) {
//            var keys = jedis.keys("login:testcase:*");
//            if (!keys.isEmpty()) {
//                jedis.del(keys.toArray(new String[0]));
//            }
//        }
//    }
}
