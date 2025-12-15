-- phpMyAdmin SQL Dump
-- version 5.2.1deb3
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 15, 2025 at 09:06 AM
-- Server version: 10.11.13-MariaDB-0ubuntu0.24.04.1
-- PHP Version: 8.3.6

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `customer_transactions_details`
--

-- --------------------------------------------------------

--
-- Table structure for table `accounts`
--

CREATE TABLE `accounts` (
                            `id` int(20) NOT NULL,
                            `account_number` varchar(20) NOT NULL,
                            `service_name` varchar(20) NOT NULL,
                            `customer_id` int(15) NOT NULL,
                            `balance` float NOT NULL DEFAULT 0,
                            `created_at` timestamp NOT NULL,
                            `update_at` timestamp NOT NULL,
                            `created_by` varchar(15) DEFAULT NULL,
                            `updated_by` varchar(15) DEFAULT NULL,
                            `meta_data` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL CHECK (json_valid(`meta_data`))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `customers`
--

CREATE TABLE `customers` (
                             `id` int(11) NOT NULL,
                             `name` varchar(50) NOT NULL,
                             `national_id` varchar(10) NOT NULL,
                             `phone` varchar(15) NOT NULL,
                             `email` varchar(50) NOT NULL,
                             `country` varchar(30) NOT NULL,
                             `county` varchar(50) NOT NULL,
                             `address` varchar(100) NOT NULL,
                             `pin` varchar(100) DEFAULT NULL,
                             `access_token` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `transactions`
--

CREATE TABLE `transactions` (
                                `id` int(15) NOT NULL,
                                `customer_id` int(15) NOT NULL,
                                `amount` float NOT NULL DEFAULT 0,
                                `service_terminal` varchar(20) NOT NULL,
                                `initiated_by` varchar(20) NOT NULL,
                                `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
                                `update_at` timestamp NULL DEFAULT current_timestamp(),
                                `created_by` varchar(20) DEFAULT NULL,
                                `updated_by` varchar(20) DEFAULT NULL,
                                `more_details` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL CHECK (json_valid(`more_details`))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `accounts`
--
ALTER TABLE `accounts`
    ADD PRIMARY KEY (`id`);

--
-- Indexes for table `customers`
--
ALTER TABLE `customers`
    ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `accounts`
--
ALTER TABLE `accounts`
    MODIFY `id` int(20) NOT NULL AUTO_INCREMENT;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
