package com.nayika.beauty.controller;

import com.nayika.beauty.model.Product;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Controller
public class BeautyStoreController {

    @Value("${app.version:5.0.0}")
    private String appVersion;

    @Value("${app.environment:Production-Lab}")
    private String environment;

    public record QuickCategoryTile(String label, String filterCategory, String imageUrl) {}

    private static final List<QuickCategoryTile> QUICK_TILES = List.of(
            new QuickCategoryTile("Free Gifts", "All",
                    "https://images.unsplash.com/photo-1596462502278-27bfdc403348?auto=format&fit=crop&w=400&q=80"),
            new QuickCategoryTile("Luxe", "Fragrance",
                    "https://images.unsplash.com/photo-1541643600914-78b084683601?auto=format&fit=crop&w=400&q=80"),
            new QuickCategoryTile("Makeup", "Makeup",
                    "https://images.unsplash.com/photo-1586495777744-4413f21062fa?auto=format&fit=crop&w=400&q=80"),
            new QuickCategoryTile("Skin", "Skin",
                    "https://images.unsplash.com/photo-1620916566398-39f1143ab7be?auto=format&fit=crop&w=400&q=80"),
            new QuickCategoryTile("Hair", "Hair",
                    "https://images.unsplash.com/photo-1526947425960-945c6e72858f?auto=format&fit=crop&w=400&q=80"),
            new QuickCategoryTile("Fragrances", "Fragrance",
                    "https://images.unsplash.com/photo-1615634260167-c8cdede054de?auto=format&fit=crop&w=400&q=80"),
            new QuickCategoryTile("Bath & Body", "Bath & Body",
                    "https://images.unsplash.com/photo-1611930022073-b7a4ba5fcccd?auto=format&fit=crop&w=400&q=80"),
            new QuickCategoryTile("Appliances", "Hair",
                    "https://images.unsplash.com/photo-1590439471364-192aa70c0b53?auto=format&fit=crop&w=400&q=80")
    );

    private static final List<Product> PRODUCTS = List.of(
            new Product(1L, "Nayika So Matte! Creamy Lip Color - Ruby Rush", "Nayika Cosmetics", "Makeup",
                    359.0, 599.0, 4.7, 18420, "4.2g • 18 Shades", "PINK FRIDAY 40% OFF", "Free Mini Kajal on ₹799+",
                    List.of("#b11226", "#9e1b32", "#c84b61", "#7a1c24"),
                    "https://images.unsplash.com/photo-1586495777744-4413f21062fa?auto=format&fit=crop&w=600&q=80",
                    "Rich pigment one-stroke velvet matte lipstick with jojoba oil and Vitamin E."),
            new Product(2L, "Aura Botanicals 24K Gold & Rosehip Radiance Elixir", "Aura Botanicals", "Skin",
                    799.0, 1599.0, 4.8, 9340, "30ml", "UP TO 50% OFF", "Free Gua Sha Mini",
                    List.of(),
                    "https://images.unsplash.com/photo-1620916566398-39f1143ab7be?auto=format&fit=crop&w=600&q=80",
                    "Cold-pressed brightening facial oil for glass-skin glow and overnight barrier repair."),
            new Product(3L, "Nayika All Day Matte Dewy Skin Tint SPF 30", "Nayika Cosmetics", "Makeup",
                    599.0, 999.0, 4.6, 6120, "35ml • 12 Shades", "40% OFF", "Free Blending Sponge",
                    List.of("#f3cfb6", "#e5b592", "#c88d67", "#9a6342"),
                    "https://images.unsplash.com/photo-1596462502278-27bfdc403348?auto=format&fit=crop&w=600&q=80",
                    "Weightless serum foundation with hyaluronic acid, niacinamide & broad-spectrum SPF 30."),
            new Product(4L, "Kaya Roots Hibiscus & Moroccan Argan Spa Mask", "Kaya Roots", "Hair",
                    449.0, 899.0, 4.7, 12450, "200g", "50% OFF", "Extra 10% Off on Combo",
                    List.of(),
                    "https://images.unsplash.com/photo-1526947425960-945c6e72858f?auto=format&fit=crop&w=600&q=80",
                    "Salon-grade deep repair hair masque for frizz control, shine, and split-end recovery."),
            new Product(5L, "Noor Atelier Midnight Oud & Sambac Jasmine EDP", "Noor Atelier", "Fragrance",
                    1249.0, 2499.0, 4.9, 4890, "50ml", "LUXE 50% OFF", "Free 10ml Travel Spray",
                    List.of(),
                    "https://images.unsplash.com/photo-1541643600914-78b084683601?auto=format&fit=crop&w=600&q=80",
                    "Intense long-wearing Eau de Parfum crafted with Indian jasmine, saffron & warm agarwood."),
            new Product(6L, "DermaPure 5-Ceramide + Cica Barrier Repair Cream", "DermaPure", "Skin",
                    349.0, 699.0, 4.8, 15780, "50g", "50% OFF", "Free Cleanser Sachet",
                    List.of(),
                    "https://images.unsplash.com/photo-1611930022073-b7a4ba5fcccd?auto=format&fit=crop&w=600&q=80",
                    "Fragrance-free dermatologist-tested moisturizer that heals compromised skin barrier in 72 hrs."),
            new Product(7L, "Nayika Naturals Rose Quartz Roller & Gua Sha Kit", "Nayika Naturals", "Bath & Body",
                    674.0, 1499.0, 4.6, 5310, "2-Pc Set", "55% OFF", "Velvet Travel Pouch Included",
                    List.of("#f4c2c2", "#e8a5b5"),
                    "https://images.unsplash.com/photo-1590439471364-192aa70c0b53?auto=format&fit=crop&w=600&q=80",
                    "Authentic hand-polished rose quartz facial sculpting tools for de-puffing & lymphatic massage."),
            new Product(8L, "Nayika Black Magic Gel Kajal & Curl Mascara Duo", "Nayika Cosmetics", "Makeup",
                    292.0, 650.0, 4.7, 21900, "Combo Pack", "55% OFF", "Free Micellar Water 50ml",
                    List.of("#111111", "#2c1e16"),
                    "https://images.unsplash.com/photo-1631214524020-7e18db9a8f92?auto=format&fit=crop&w=600&q=80",
                    "24-hour smudge-proof intense black kajal paired with waterproof volume-boosting mascara.")
    );

    @GetMapping("/")
    public String home(@RequestParam(value = "category", required = false, defaultValue = "All") String category,
                       @RequestParam(value = "q", required = false, defaultValue = "") String query,
                       Model model) {
        List<Product> filtered = PRODUCTS.stream()
                .filter(p -> category.equalsIgnoreCase("All") || p.category().equalsIgnoreCase(category))
                .filter(p -> query.isBlank()
                        || p.name().toLowerCase().contains(query.toLowerCase())
                        || p.brand().toLowerCase().contains(query.toLowerCase())
                        || p.category().toLowerCase().contains(query.toLowerCase())
                        || p.description().toLowerCase().contains(query.toLowerCase()))
                .toList();

        model.addAttribute("products", filtered);
        model.addAttribute("quickTiles", QUICK_TILES);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("searchQuery", query);
        model.addAttribute("subNavCategories", List.of(
                "Makeup", "Skin", "Hair", "Appliances", "Bath & Body",
                "Natural", "Mom & Baby", "Health & Wellness", "Men",
                "Fragrance", "Fashion Selects"
        ));
        model.addAttribute("appVersion", appVersion);
        model.addAttribute("environment", environment);
        model.addAttribute("hostName", getHostName());
        model.addAttribute("javaVersion", System.getProperty("java.version"));
        model.addAttribute("serverTime", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        return "index";
    }

    @GetMapping("/api/products")
    @ResponseBody
    public List<Product> getProductsApi() {
        return PRODUCTS;
    }

    @GetMapping("/api/info")
    @ResponseBody
    public Map<String, Object> getDeploymentInfo() {
        return Map.of(
                "application", "Nayika Beauty Store — Pink Friday Sale UI",
                "version", appVersion,
                "environment", environment,
                "javaVersion", System.getProperty("java.version"),
                "osName", System.getProperty("os.name"),
                "hostName", getHostName(),
                "status", "UP"
        );
    }

    private String getHostName() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (Exception e) {
            return "unknown-host";
        }
    }
}
