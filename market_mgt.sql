-- phpMyAdmin SQL Dump
-- version 5.1.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Sep 24, 2022 at 10:11 AM
-- Server version: 10.4.19-MariaDB
-- PHP Version: 8.0.7

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `market_mgt`
--

DELIMITER $$
--
-- Procedures
--
CREATE DEFINER=`root`@`localhost` PROCEDURE `add_categories` (IN `c_name` VARCHAR(20), IN `c_det` TEXT)  INSERT INTO categories (Name, Det) VALUES(c_name, c_det)$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `add_products` (IN `p_name` VARCHAR(50), IN `p_cat` VARCHAR(20), IN `p_qua` INT(5), IN `p_price` DOUBLE)  INSERT INTO products (Name, Category, Quantity, Price) VALUES(p_name, p_cat, p_qua, p_price)$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `add_sellers` (IN `s_name` VARCHAR(30), IN `s_mob` BIGINT(10), IN `s_pass` VARCHAR(20), IN `s_gen` VARCHAR(6))  INSERT INTO sellers (Name, Mobile, Pass, Gen) VALUES (s_name, s_mob, s_pass, s_gen)$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `add_transaction` (IN `s_name` VARCHAR(50), IN `t_prod` INT(5), IN `t_amou` DOUBLE)  INSERT INTO transactions (Seller_Name, Total_Products, Total_Amount, Date, Time) VALUES (s_name, t_prod, t_amou, CURRENT_DATE, CURRENT_TIME)$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `check_admin` (IN `a_name` VARCHAR(50), IN `a_pass` VARCHAR(50), OUT `ret_name` VARCHAR(50))  SELECT admins.Name INTO ret_name FROM admins WHERE admins.Name=a_name AND admins.Pass=a_pass$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `delete_categories` (IN `ids` VARCHAR(150))  EXECUTE ids$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `get_admin_pass` (IN `a_name` VARCHAR(50), OUT `a_pass` VARCHAR(50))  SELECT admins.Pass INTO a_pass FROM admins WHERE admins.Name=a_name$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `update_categories` (IN `c_id` INT, IN `c_name` VARCHAR(20), IN `c_det` TEXT)  UPDATE categories SET categories.Name=c_name, categories.Det=c_det WHERE categories.Id=c_id$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `update_products` (IN `p_name` VARCHAR(50), IN `p_cat` VARCHAR(20), IN `p_qua` INT(5), IN `p_price` DOUBLE, IN `p_id` INT(10))  UPDATE products SET Name=p_name, Category=p_cat, Quantity=p_qua, Price=p_price WHERE Id=p_id$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `update_p_qua` (IN `p_qua` INT(10), IN `p_id` INT(10))  UPDATE products SET Quantity=p_qua WHERE Id=p_id$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `update_sellers` (IN `s_name` VARCHAR(30), IN `s_mob` BIGINT(10), IN `s_pass` VARCHAR(20), IN `s_gen` VARCHAR(6), IN `s_id` INT(10))  UPDATE sellers SET Name=s_name, Mobile=s_mob, Pass=s_pass, Gen=s_gen WHERE Id=s_id$$

DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `admins`
--

CREATE TABLE `admins` (
  `Id` int(11) NOT NULL,
  `Name` varchar(20) NOT NULL,
  `Pass` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `admins`
--

INSERT INTO `admins` (`Id`, `Name`, `Pass`) VALUES
(30, 'Hardip', '1111'),
(44, 'Admin', 'admin'),
(46, 'Admin 3', 'a3a3');

-- --------------------------------------------------------

--
-- Table structure for table `categories`
--

CREATE TABLE `categories` (
  `Id` int(11) NOT NULL,
  `Name` varchar(20) NOT NULL,
  `Det` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `categories`
--

INSERT INTO `categories` (`Id`, `Name`, `Det`) VALUES
(45, 'Mobiles', 'This is the category for the smartphones.'),
(71, 'Drinks', 'This are liqed items.'),
(72, 'Electronics', 'This are electronic items.'),
(73, 'Earphones', 'This category contais all type of earphones.'),
(74, 'Clothes', 'All type of clothes for mens and childrens.'),
(75, 'Laptops', 'These are the laptops like computers.'),
(76, 'Watches', 'Wearable watches can found in this category.'),
(77, 'Grains', 'This category contains all grains.'),
(78, 'Shoes', 'All of the shoes are here.'),
(79, 'Glasses', 'This is the category for the glasses.');

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

CREATE TABLE `products` (
  `Id` int(11) NOT NULL,
  `Name` varchar(50) NOT NULL,
  `Category` varchar(20) NOT NULL,
  `Quantity` int(11) NOT NULL,
  `Price` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `products`
--

INSERT INTO `products` (`Id`, `Name`, `Category`, `Quantity`, `Price`) VALUES
(1, 'Sprite', 'Drinks', 83, 10),
(5, 'Oppo', 'Mobiles', 180, 18999),
(6, 'Vivo', 'Mobiles', 88, 80999),
(9, 'Wheat', 'Grains', 45, 640),
(10, 'Black Glasses', 'Glasses', 183, 399),
(11, 'LG Refrigerator', 'Electronics', 236, 16999),
(12, 'Orage T-Shirt', 'Clothes', 24, 599),
(13, 'HP Laptop(1TB, i9)', 'Laptops', 12, 119990),
(14, 'Titan Watch(Golden)', 'Watches', 125, 2698),
(15, 'Adidas Shoes', 'Shoes', 80, 7999),
(16, 'Cocacola', 'Drinks', 60, 40),
(17, 'Cooler', 'Electronics', 65, 12999),
(18, 'Yellow Glasses', 'Glasses', 133, 699),
(19, 'Transperent Glasses', 'Glasses', 75, 249),
(20, 'Macbook Pro', 'Laptops', 22, 239999),
(21, 'Fastrack Watch', 'Watches', 55, 5990),
(22, 'Rice', 'Grains', 714, 580),
(23, 'Millet', 'Grains', 468, 565),
(24, 'Fizz', 'Drinks', 118, 30),
(25, 'Orange', 'Drinks', 95, 15),
(26, 'Huwai P40', 'Mobiles', 20, 78990),
(27, 'Apple 14 Max', 'Mobiles', 34, 159999),
(28, 'Oppo F19', 'Mobiles', 175, 19990),
(29, 'White Shirt', 'Clothes', 12, 499),
(30, 'Blue Jeans', 'Clothes', 20, 699),
(31, 'Sky Cotton Pant', 'Clothes', 37, 799),
(32, 'Geyser', 'Electronics', 45, 26999),
(33, 'Dell Laptop(i3, 512GB)', 'Laptops', 110, 29999),
(34, 'Lenovo Slim 3(i5)', 'Laptops', 211, 45999),
(35, 'Mango Soda', 'Drinks', 80, 10),
(36, 'Digital Glasses', 'Glasses', 86, 1299),
(37, 'Vivo Y71', 'Mobiles', 18, 11999),
(38, 'Samsung S22 Ultra', 'Mobiles', 48, 108999),
(39, 'Apple Watch 8', 'Watches', 81, 21999),
(40, 'Realme Buds', 'Earphones', 144, 498),
(41, 'iPods', 'Earphones', 73, 13999),
(42, 'Apple Headphones Pro', 'Earphones', 14, 59999),
(43, 'Moja', 'Clothes', 38, 89),
(44, 'Black T-Shirt', 'Clothes', 35, 299),
(45, 'Brown Shirt', 'Clothes', 80, 449),
(46, 'Black Cotton Pant', 'Clothes', 40, 990),
(47, 'Asus Gaming Laptop', 'Laptops', 61, 329999),
(48, 'Nokia Keypad Mobile', 'Mobiles', 227, 2699),
(49, 'Digital Watch', 'Watches', 30, 4299),
(50, 'Blue Shoes', 'Shoes', 14, 399),
(51, 'Sports Shoes', 'Shoes', 80, 7999),
(52, 'A.C.', 'Electronics', 331, 15000),
(53, 'Washing Machine', 'Electronics', 30, 21999),
(55, 'OnePlus 10 Pro', 'Mobiles', 65, 55999.25),
(56, 'Samsung Tab S9', 'Laptops', 48, 119999),
(58, 'iphone 14 pro max', 'Mobiles', 77, 129999),
(59, 'jordan ', 'Shoes', 46, 12999),
(60, 'black dog', 'Drinks', 10, 2500);

-- --------------------------------------------------------

--
-- Table structure for table `sellers`
--

CREATE TABLE `sellers` (
  `Id` int(11) NOT NULL,
  `Name` varchar(50) NOT NULL,
  `Mobile` bigint(10) NOT NULL,
  `Pass` varchar(20) NOT NULL,
  `Gen` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `sellers`
--

INSERT INTO `sellers` (`Id`, `Name`, `Mobile`, `Pass`, `Gen`) VALUES
(1, 'Hardip', 9879879877, '1111', 'Male'),
(10, 'Raj', 9090909090, 'rrrr', 'Male'),
(14, 'Scott', 9989988988, 'tiger', 'Male');

-- --------------------------------------------------------

--
-- Table structure for table `transactions`
--

CREATE TABLE `transactions` (
  `Id` int(10) NOT NULL,
  `Seller_Name` varchar(50) NOT NULL,
  `Total_Products` int(5) NOT NULL,
  `Total_Amount` double NOT NULL,
  `Date` date NOT NULL,
  `Time` time NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `transactions`
--

INSERT INTO `transactions` (`Id`, `Seller_Name`, `Total_Products`, `Total_Amount`, `Date`, `Time`) VALUES
(1, 'Hardip', 25, 381000, '2022-09-07', '22:24:54'),
(6, 'Hardip', 74, 7688784, '2022-09-11', '18:00:46');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admins`
--
ALTER TABLE `admins`
  ADD PRIMARY KEY (`Id`),
  ADD UNIQUE KEY `Name` (`Name`);

--
-- Indexes for table `categories`
--
ALTER TABLE `categories`
  ADD PRIMARY KEY (`Id`);

--
-- Indexes for table `products`
--
ALTER TABLE `products`
  ADD PRIMARY KEY (`Id`);

--
-- Indexes for table `sellers`
--
ALTER TABLE `sellers`
  ADD PRIMARY KEY (`Id`);

--
-- Indexes for table `transactions`
--
ALTER TABLE `transactions`
  ADD PRIMARY KEY (`Id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `admins`
--
ALTER TABLE `admins`
  MODIFY `Id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=48;

--
-- AUTO_INCREMENT for table `categories`
--
ALTER TABLE `categories`
  MODIFY `Id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=81;

--
-- AUTO_INCREMENT for table `products`
--
ALTER TABLE `products`
  MODIFY `Id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=61;

--
-- AUTO_INCREMENT for table `sellers`
--
ALTER TABLE `sellers`
  MODIFY `Id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT for table `transactions`
--
ALTER TABLE `transactions`
  MODIFY `Id` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
