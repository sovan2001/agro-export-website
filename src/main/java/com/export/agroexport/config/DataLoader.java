package com.export.agroexport.config;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.export.agroexport.repository.ProductRepository;
import com.export.agroexport.model.Product;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(ProductRepository repo) {
        return args -> {
            // Tea Section
            repo.save(new Product(null, "Tea", "Assam Tea",
                    "Indulge in the robust, full-bodied character of our premium Assam Tea. Cultivated in the lush, rainy landscapes of India, this deeply malty black tea delivers a rich, invigorating flavor profile that is perfect for jump-starting your morning.",
                    "assets/images/assam_tea.webp"));

            repo.save(new Product(null, "Tea", "Darjeeling Tea",
                    "Widely celebrated as the Champagne of Teas, our Darjeeling offers a delicate, exquisitely floral aroma. Harvested from high-altitude estates, each cup provides a uniquely soothing, luxurious experience with light muscatel notes.",
                    "assets/images/darjeeling-tea.jpg"));

            repo.save(new Product(null, "Tea", "Green Tea",
                    "Revitalize your body and mind with our locally sourced organic Green Tea. Packed with naturally occurring antioxidants and metabolism-boosting properties, it offers a remarkably refreshing, clean taste for your daily wellness routing.",
                    "assets/images/green-tea.png"));

            // Rice Section
            repo.save(new Product(null, "Rice", "Basmati Rice",
                    "Experience the majesty of true authentic Basmati Rice. Renowned for its extraordinarily long, slender grains, our heavily aromatic rice fluffs up perfectly to serve alongside your favorite, complex curries and biryanis.",
                    "assets/images/basmati_rice.jpg"));

            repo.save(new Product(null, "Rice", "Sona Masoori",
                    "A brilliantly versatile, lightweight, and medium-grain rice. Highly digestible and unpolished, Sona Masoori is the perfect everyday dietary choice to beautifully compliment traditional southern Indian dishes and lentil soups.",
                    "assets/images/Sona-Masoori.webp"));

            repo.save(new Product(null, "Rice", "Jasmine Rice",
                    "Elevate your Asian-inspired meals with our premium Jasmine Rice. This sweet-scented, subtly sticky long-grain rice originates from the finest paddies of South-East Asia and cooks to a remarkably soft, tender perfection.",
                    "assets/images/jasmine-rice.png"));

            // Spices Section
            repo.save(new Product(null, "Spices", "Turmeric",
                    "Sourced from traditional organic farms, our deeply vibrant, high-curcumin turmeric powder possesses incredibly powerful anti-inflammatory antioxidant properties alongside its iconic natural golden hue. An absolute necessity for any well-equipped kitchen.",
                    "assets/images/turmeric.jpg"));

            repo.save(new Product(null, "Spices", "Cardamom",
                    "Experience the royal touch of highly aromatic, premium green cardamom pods. Hand-picked from exclusive estates to ensure massive flavor, they offer a complex floral sweetness perfect for elevating indulgent desserts and savory dishes.",
                    "assets/images/cardamom.png"));

            repo.save(new Product(null, "Spices", "Black Pepper",
                    "Delivering an incredibly bold, sharp, and pungent kick, our premium black peppercorns are carefully sun-dried to perfection. Guaranteed to provide an intense and robust flavor profile that dramatically transforms any everyday meal.",
                    "assets/images/black-pepper.png"));

            // Pulses Section
            repo.save(new Product(null, "Pulses", "Chickpeas",
                    "Packed densely with essential plant-based proteins, fiber, and vital nutrients, our premium export-quality chickpeas are exceptionally versatile. Perfect for crafting authentic creamy hummus, hearty stews, and roasted snacks.",
                    "assets/images/chickpeas.jpg"));

            repo.save(new Product(null, "Pulses", "Red Lentils",
                    "Incredibly quick-cooking and deeply nutritious, our superior-grade split red lentils (masoor dal) provide essential dietary fiber and a mild, beautifully earthy flavor that breaks down perfectly into rich, comforting healthy soups.",
                    "assets/images/red-lentils.png"));

            // Vegetables Section
            repo.save(new Product(null, "Vegetables", "Potato",
                    "Farm-fresh, earth-grown, and exceptionally versatile high-quality potatoes. Whether you plan on roasting them to a crisp, mashing them into a creamy side, or baking them whole, these potatoes deliver unbeatable texture and taste.",
                    "assets/images/potato.png"));

            repo.save(new Product(null, "Vegetables", "Leafy Vegetables",
                    "Invigorate your daily wellness with our vibrantly green, highly nutrient-dense selection of fresh leafy greens. Carefully encompassing organic spinach, kale, and lettuce varieties, they arrive incredibly fresh for your ultimate crisp salads.",
                    "assets/images/leafy-vegetables.png"));

            repo.save(new Product(null, "Vegetables", "Bell Pepper",
                    "Crisp, inherently sweet, and remarkably vibrant, our multi-colored bell peppers are an absolute treasure. Packed vividly with incredible amounts of essential vitamin C, they bring an undeniable crunch and dynamic color to every dish.",
                    "assets/images/bell-pepper.png"));
        };
    }
}
