
package com.ecommerce.evaluation;

import com.ecommerce.model.Product;

import java.math.BigDecimal;
import java.util.List;

public class EvaluationDataset {

    public static List<Product> getProducts() {

        return List.of(
                createProduct(1, "Wireless Headphones",
                        "Bluetooth headphones with noise cancellation and deep bass"),

                createProduct(2, "Gaming Headset",
                        "Wired gaming headphones with microphone and surround sound"),

                createProduct(3, "Bluetooth Earbuds",
                        "Compact wireless earbuds with charging case"),

                createProduct(4, "Studio Headphones",
                        "Professional over-ear headphones for music production"),

                createProduct(5, "Wireless Mouse",
                        "Ergonomic wireless computer mouse with adjustable DPI"),

                createProduct(6, "Gaming Mouse",
                        "High precision gaming mouse with RGB lighting and programmable buttons"),

                createProduct(7, "Mechanical Keyboard",
                        "RGB mechanical keyboard with tactile switches for gaming"),

                createProduct(8, "Wireless Keyboard",
                        "Compact wireless keyboard for desktop computers"),

                createProduct(9, "USB Keyboard",
                        "Standard wired keyboard with USB connection"),

                createProduct(10, "Gaming Monitor",
                        "27 inch monitor with 144Hz refresh rate for gaming"),

                createProduct(11, "Computer Monitor",
                        "Full HD LED monitor for office and everyday computer use"),

                createProduct(12, "Laptop Stand",
                        "Adjustable aluminum laptop stand for better ergonomics"),

                createProduct(13, "Laptop Backpack",
                        "Water resistant backpack with padded laptop compartment"),

                createProduct(14, "USB Flash Drive",
                        "Portable USB storage drive with 64GB capacity"),

                createProduct(15, "External SSD",
                        "High speed portable solid state drive for data storage"),

                createProduct(16, "Power Bank",
                        "Portable 20000mAh battery charger for smartphones"),

                createProduct(17, "Fast Charger",
                        "USB-C fast charging adapter for mobile phones"),

                createProduct(18, "Wireless Charger",
                        "Qi wireless charging pad for compatible smartphones"),

                createProduct(19, "Smartphone",
                        "Android smartphone with AMOLED display and 128GB storage"),

                createProduct(20, "Phone Case",
                        "Protective silicone case for smartphones"),

                createProduct(21, "Bluetooth Speaker",
                        "Portable wireless speaker with powerful bass"),

                createProduct(22, "Webcam",
                        "Full HD USB webcam for video conferencing and streaming"),

                createProduct(23, "Microphone",
                        "USB condenser microphone for recording and podcasting"),

                createProduct(24, "Graphics Tablet",
                        "Digital drawing tablet for artists and graphic designers"),

                createProduct(25, "HDMI Cable",
                        "High speed HDMI cable for connecting monitors and televisions"),

                // Additional evaluation products

                createProduct(26, "WiFi Router",
                        "Dual band wireless router with high speed internet connectivity"),

                createProduct(27, "Network Switch",
                        "Gigabit Ethernet switch for connecting multiple computers"),

                createProduct(28, "Ethernet Cable",
                        "Cat6 LAN cable for wired network and internet connections"),

                createProduct(29, "USB Hub",
                        "Multiport USB hub with four additional USB connections"),

                createProduct(30, "Laptop Charger",
                        "Universal laptop power adapter with fast charging support"),

                createProduct(31, "Gaming Laptop",
                        "High performance laptop with dedicated graphics card and fast processor"),

                createProduct(32, "Desktop Computer",
                        "Desktop PC with powerful processor and large memory capacity"),

                createProduct(33, "Graphics Card",
                        "Dedicated GPU for gaming, video editing and graphics processing"),

                createProduct(34, "Computer Processor",
                        "Multi core CPU for desktop computing and multitasking"),

                createProduct(35, "Computer RAM",
                        "16GB DDR4 memory module for desktop computer performance"),

                createProduct(36, "Motherboard",
                        "ATX motherboard supporting modern processors and memory"),

                createProduct(37, "Computer Case",
                        "Desktop PC cabinet with cooling fans and tempered glass panel"),

                createProduct(38, "CPU Cooler",
                        "Air cooling system for maintaining low processor temperatures"),

                createProduct(39, "Webcam Microphone",
                        "Built in microphone webcam for online meetings and video calls"),

                createProduct(40, "Digital Camera",
                        "Mirrorless digital camera for photography and video recording"),

                createProduct(41, "Camera Tripod",
                        "Adjustable tripod stand for digital cameras and video recording"),

                createProduct(42, "Ring Light",
                        "LED ring light for photography, streaming and video recording"),

                createProduct(43, "Laser Printer",
                        "Monochrome laser printer for fast office document printing"),

                createProduct(44, "Wireless Printer",
                        "WiFi enabled inkjet printer for wireless document printing"),

                createProduct(45, "Gaming Controller",
                        "Wireless gamepad controller for PC and console gaming"),

                createProduct(46, "Gaming Chair",
                        "Ergonomic gaming chair with adjustable height and back support"),

                createProduct(47, "VR Headset",
                        "Virtual reality headset for immersive gaming and entertainment"),

                createProduct(48, "External Hard Drive",
                        "Portable 2TB hard disk drive for backup and file storage"),

                createProduct(49, "Memory Card",
                        "128GB microSD memory card for smartphones and cameras"),

                createProduct(50, "Portable SSD",
                        "Compact external solid state drive with USB-C connectivity"),

                createProduct(51, "Smartwatch",
                        "Fitness smartwatch with heart rate tracking and activity monitoring"),

                createProduct(52, "Fitness Tracker",
                        "Wearable activity band for step counting and sleep tracking"),

                createProduct(53, "Tablet",
                        "Android tablet with touchscreen display for reading and entertainment"),

                createProduct(54, "E Reader",
                        "Electronic book reader with glare free display and long battery life"),

                createProduct(55, "Projector",
                        "Full HD multimedia projector for presentations and home cinema"),

                createProduct(56, "Soundbar",
                        "Home theater soundbar with wireless subwoofer and surround audio"),

                createProduct(57, "Surge Protector",
                        "Power strip with multiple outlets and electrical surge protection"),

                createProduct(58, "Laptop Cooling Pad",
                        "USB powered cooling pad with fans for laptop temperature control"),

                createProduct(59, "Bluetooth Adapter",
                        "USB Bluetooth receiver for wireless device connectivity"),

                createProduct(60, "Document Scanner",
                        "High resolution document scanner for digitizing office paperwork")
        );
    }

    private static Product createProduct(
            int id,
            String name,
            String description) {

        Product product = new Product();

        product.setProductId(id);
        product.setProductName(name);
        product.setDescription(description);
        product.setPrice(new BigDecimal("1000.00"));
        product.setStockQuantity(10);

        return product;
    }
}
