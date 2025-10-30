-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Oct 30, 2025 at 10:59 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `toothstationdb`
--

-- --------------------------------------------------------

--
-- Table structure for table `appointments`
--

CREATE TABLE `appointments` (
  `appointment_id` int(11) NOT NULL,
  `patient_id` int(11) DEFAULT NULL,
  `history_id` int(11) DEFAULT NULL,
  `service_id` int(11) DEFAULT NULL,
  `timeslot` varchar(50) DEFAULT NULL,
  `apt_date` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `appointments`
--

INSERT INTO `appointments` (`appointment_id`, `patient_id`, `history_id`, `service_id`, `timeslot`, `apt_date`) VALUES
(9, 9, 10, 1, '05:00 PM', '2025-10-23'),
(12, 12, 13, 8, '11:00 AM', '2025-10-23'),
(13, 13, 14, 3, '02:00 PM', '2025-10-24'),
(14, 14, 15, 1, '09:00 AM', '2025-10-25'),
(15, 15, 16, 1, '03:00 PM', '2025-10-22'),
(16, 16, 17, 1, '04:00 PM', '2025-10-22'),
(18, 18, 19, 11, '05:00 PM', '2025-10-22'),
(20, 20, 21, 1, '04:00 PM', '2025-10-22');

-- --------------------------------------------------------

--
-- Table structure for table `cancelled_appointments`
--

CREATE TABLE `cancelled_appointments` (
  `cancelled_id` int(11) NOT NULL,
  `appointment_id` int(11) NOT NULL,
  `patient_id` int(11) NOT NULL,
  `history_id` int(11) DEFAULT NULL,
  `service_id` int(11) DEFAULT NULL,
  `timeslot` varchar(50) DEFAULT NULL,
  `apt_date` date DEFAULT NULL,
  `cancelled_date` datetime DEFAULT current_timestamp(),
  `reason` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `cancelled_appointments`
--

INSERT INTO `cancelled_appointments` (`cancelled_id`, `appointment_id`, `patient_id`, `history_id`, `service_id`, `timeslot`, `apt_date`, `cancelled_date`, `reason`) VALUES
(1, 2, 2, 3, 2, '10:00 AM', '2025-10-22', '2025-10-22 07:54:28', 'Cancelled by patient'),
(2, 2, 2, 3, 2, '10:00 AM', '2025-10-22', '2025-10-22 07:55:17', 'Cancelled by patient'),
(3, 2, 2, 3, 2, '10:00 AM', '2025-10-22', '2025-10-22 08:00:14', 'Cancelled by patient'),
(4, 3, 3, 4, 2, '11:00 AM', '2025-10-22', '2025-10-22 08:07:28', 'Cancelled by patient'),
(5, 4, 4, 5, 2, '01:00 PM', '2025-10-24', '2025-10-22 08:12:41', 'Cancelled by patient'),
(6, 5, 5, 6, 4, '10:00 AM', '2025-10-23', '2025-10-22 08:32:17', 'Cancelled by patient'),
(7, 7, 7, 8, 2, '10:00 AM', '2025-10-22', '2025-10-22 08:40:38', 'Cancelled by patient'),
(8, 8, 8, 9, 1, '09:00 AM', '2025-10-22', '2025-10-22 08:47:51', 'Cancelled by patient'),
(9, 10, 10, 11, 1, '09:00 AM', '2025-10-23', '2025-10-22 11:43:47', 'Cancelled by patient'),
(10, 11, 11, 12, 1, '10:00 AM', '2025-10-23', '2025-10-22 11:43:56', 'Cancelled by patient'),
(11, 17, 17, 18, 1, '02:00 PM', '2025-10-22', '2025-10-22 12:25:59', 'Cancelled by patient');

-- --------------------------------------------------------

--
-- Table structure for table `finished_appointments`
--

CREATE TABLE `finished_appointments` (
  `finished_id` int(11) NOT NULL,
  `appointment_id` int(11) DEFAULT NULL,
  `patient_id` int(11) DEFAULT NULL,
  `service_id` int(11) DEFAULT NULL,
  `date` date DEFAULT NULL,
  `time` varchar(50) DEFAULT NULL,
  `cost` decimal(10,2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `finished_appointments`
--

INSERT INTO `finished_appointments` (`finished_id`, `appointment_id`, `patient_id`, `service_id`, `date`, `time`, `cost`) VALUES
(2, 21, 21, 1, '2025-10-22', '01:00 PM', 1000.00);

-- --------------------------------------------------------

--
-- Table structure for table `medical_history`
--

CREATE TABLE `medical_history` (
  `history_id` int(11) NOT NULL,
  `patient_id` int(11) DEFAULT NULL,
  `diabetes` varchar(5) DEFAULT NULL,
  `bleeding` varchar(5) DEFAULT NULL,
  `drug_sensitivity` varchar(5) DEFAULT NULL,
  `heart_condition` varchar(5) DEFAULT NULL,
  `high_blood` varchar(5) DEFAULT NULL,
  `rheumatic_fever` varchar(5) DEFAULT NULL,
  `pregnant` varchar(5) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `medical_history`
--

INSERT INTO `medical_history` (`history_id`, `patient_id`, `diabetes`, `bleeding`, `drug_sensitivity`, `heart_condition`, `high_blood`, `rheumatic_fever`, `pregnant`) VALUES
(3, 2, 'No', 'No', 'No', 'No', 'No', 'No', 'Yes'),
(4, 3, 'Yes', 'No', 'No', 'No', 'Yes', 'No', 'No'),
(5, 4, 'No', 'No', 'Yes', 'Yes', 'Yes', 'Yes', 'Yes'),
(6, 5, 'No', 'Yes', 'No', 'No', 'No', 'No', 'No'),
(7, 6, 'No', 'No', 'No', 'No', 'No', 'No', 'No'),
(8, 7, 'No', 'No', 'No', 'No', 'Yes', 'No', 'Yes'),
(9, 8, 'No', 'No', 'No', 'Yes', 'Yes', 'No', 'No'),
(10, 9, 'No', 'No', 'No', 'No', 'No', 'No', 'Yes'),
(11, 10, 'Yes', 'Yes', 'No', 'No', 'No', 'No', 'No'),
(12, 11, 'No', 'No', 'No', 'Yes', 'No', 'No', 'No'),
(13, 12, 'Yes', 'No', 'No', 'No', 'No', 'No', 'No'),
(14, 13, 'No', 'No', 'No', 'No', 'No', 'Yes', 'No'),
(15, 14, 'No', 'No', 'No', 'Yes', 'No', 'No', 'No'),
(16, 15, 'No', 'No', 'Yes', 'No', 'No', 'No', 'No'),
(17, 16, 'No', 'No', 'No', 'No', 'Yes', 'Yes', 'No'),
(18, 17, 'No', 'No', 'Yes', 'No', 'No', 'No', 'No'),
(19, 18, 'No', 'No', 'No', 'No', 'No', 'Yes', 'No'),
(20, 19, 'No', 'No', 'No', 'Yes', 'No', 'No', 'No'),
(21, 20, 'No', 'No', 'No', 'Yes', 'No', 'No', 'No'),
(22, 21, 'Yes', 'No', 'No', 'No', 'No', 'No', 'No');

-- --------------------------------------------------------

--
-- Table structure for table `patients`
--

CREATE TABLE `patients` (
  `patient_id` int(11) NOT NULL,
  `first_name` varchar(50) DEFAULT NULL,
  `last_name` varchar(50) DEFAULT NULL,
  `middle` varchar(50) DEFAULT NULL,
  `address` varchar(100) DEFAULT NULL,
  `contact` varchar(20) DEFAULT NULL,
  `age` int(11) DEFAULT NULL,
  `sex` varchar(10) DEFAULT NULL,
  `occupation` varchar(50) DEFAULT NULL,
  `status` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `patients`
--

INSERT INTO `patients` (`patient_id`, `first_name`, `last_name`, `middle`, `address`, `contact`, `age`, `sex`, `occupation`, `status`) VALUES
(2, 'First Name', 'Last Name', 'M.I.', 'Address', 'Contact Number', 66, 'Female', 'Occupation', 'Single'),
(3, 'Lyca', 'Lavador', 'R', 'sgfgh', '489564896', 24, 'Female', 'student', 'Single'),
(4, 'Joshua', 'Llereza', 'T', 'Lumbia', '39574986', 23, 'Male', 'Student', 'Single'),
(5, 'Angela', 'Amion', 'B', 'ausdg', '495788', 23, 'Female', 'Student', 'Single'),
(6, 'First Name', 'Last Name', 'M.I.', 'Address', 'Contact Number', 45, 'Female', 'Occupation', 'Single'),
(7, 'First Name', 'Last Name', 'M.I.', 'Address', 'Contact Number', 45, 'Female', 'Occupation', 'Single'),
(8, 'jerome', 'gumbay', 'A', 'lumbia', '09915700766', 19, 'Male', 'IT', 'Single'),
(9, 'jerome', 'gumay', 'A', 'lumbia', '09915700766', 19, 'Male', 'teacher', 'Married'),
(10, 'Queen vanessa', 'Alvarez', 'C.', 'carmen', '09126122284', 19, 'Female', 'Student', 'Single'),
(11, 'kijie', 'delacruz', 'R.', 'carmen', '0998712354', 21, 'Male', 'Student', 'Single'),
(12, 'Harvey', 'Aberde', 'M', 'Quezon Buk.', '09972278412', 17, 'Male', 'Student', 'Single'),
(13, 'kezeil ', 'Samson', 'T.', 'Carmen', '091245678321', 18, 'Female', 'Student ', 'Single'),
(14, 'hazel', 'galvez', 'R.', 'lapasan', '09529561895', 20, 'Female', 'Student', 'Single'),
(15, 'cristian', 'deguzman', 'S.', 'cogon', '092345612134', 20, 'Male', 'Student', 'Single'),
(16, 'charm', 'Alvarez', 'A.', 'Gusa', '09631256784', 22, 'Female', 'Student', 'Single'),
(17, 'Zaldy', 'co', 'S', 'cagayan', '09874564321', 36, 'Male', 'police', 'Single'),
(18, 'winfrey', 'olila', 'T', 'camaman\'an', '09915700788', 17, 'Male', 'student', 'Single'),
(19, 'daniel', 'tenio', 'O.', 'zayas', '09915700799', 23, 'Male', 'Student', 'Single'),
(20, 'daniel', 'tenio', 'O.', 'zayas', '09915700799', 23, 'Male', 'Student', 'Single'),
(21, 'winfrey', 'co', 'T.', 'carmen', '09915700766', 20, 'Male', 'Student', 'Single');

-- --------------------------------------------------------

--
-- Table structure for table `secretary_accounts`
--

CREATE TABLE `secretary_accounts` (
  `id` int(11) NOT NULL,
  `username` varchar(100) NOT NULL,
  `first_name` varchar(100) NOT NULL,
  `middle_name` varchar(100) DEFAULT NULL,
  `last_name` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  `status` varchar(50) DEFAULT 'active',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `secretary_accounts`
--

INSERT INTO `secretary_accounts` (`id`, `username`, `first_name`, `middle_name`, `last_name`, `password`, `status`, `created_at`, `updated_at`) VALUES
(1, 'ann', 'Angela', 'Boborol', 'Amion', '12345', 'Active', '2025-10-15 18:18:57', '2025-10-22 00:51:23'),
(2, 'joshw', 'Joshua', 'T', 'Llereza', '124', 'Archived', '2025-10-15 18:33:01', '2025-10-21 07:05:13'),
(3, 'Angie', 'Ann', 'Mimi', 'Amn', '11234', 'active', '2025-10-16 16:29:16', '2025-10-16 16:29:16'),
(4, 'tine', 'Christine', 'fdgfdhg', 'Olila', '123456', 'Archived', '2025-10-16 16:55:49', '2025-10-21 00:42:16'),
(5, 'lyca1', 'lyca', 'rivero', 'lavador', 'lyca08082000', 'Archived', '2025-10-17 06:41:01', '2025-10-21 01:09:41'),
(6, 'lyca', 'lyca', 'rivero', 'lavador', 'lyca123', 'Active', '2025-10-17 07:42:10', '2025-10-21 00:56:53'),
(8, 'admin', 'novie faith', 'M.', 'Aderde', 'Password', 'active', '2025-10-21 06:19:39', '2025-10-21 06:19:39'),
(9, 'marian', 'marian', 'oriver', 'rivera', 'marian12345', 'active', '2025-10-21 07:04:48', '2025-10-21 07:04:48'),
(10, 'tine1', 'tine', 't', 'olila', '12345', 'Active', '2025-10-21 12:05:01', '2025-10-21 12:49:20'),
(11, 'tine2', 'christine', 'tenio', 'olila', '12345', 'active', '2025-10-21 13:05:27', '2025-10-21 13:05:27'),
(12, 'merci', 'Mercy', 'Amion', 'Boborol', 'Mercy123', 'Active', '2025-10-21 16:12:05', '2025-10-21 16:12:05'),
(13, 'kiffi', 'Kiff', 'Wenn', 'Ibona', '1234', 'Archived', '2025-10-22 04:23:28', '2025-10-22 04:24:02'),
(14, 'tyne5', 'christine', 'O.', 'tenio', '12345', 'active', '2025-10-22 04:26:58', '2025-10-22 04:26:58');

-- --------------------------------------------------------

--
-- Table structure for table `services`
--

CREATE TABLE `services` (
  `service_id` int(11) NOT NULL,
  `service_name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `services`
--

INSERT INTO `services` (`service_id`, `service_name`) VALUES
(1, 'Check-Up'),
(2, 'Cleaning'),
(3, 'Filling'),
(4, 'Extraction'),
(5, 'Sealants'),
(6, 'X-rays'),
(7, 'Dentures'),
(8, 'Root Canal'),
(9, 'Teeth Whitening'),
(10, 'Braces / Aligners'),
(11, 'Deep Cleaning'),
(12, 'Gum Treatment'),
(13, 'Dental Implants'),
(14, 'Veneers');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `appointments`
--
ALTER TABLE `appointments`
  ADD PRIMARY KEY (`appointment_id`),
  ADD KEY `patient_id` (`patient_id`),
  ADD KEY `history_id` (`history_id`),
  ADD KEY `fk_appointments_service` (`service_id`);

--
-- Indexes for table `cancelled_appointments`
--
ALTER TABLE `cancelled_appointments`
  ADD PRIMARY KEY (`cancelled_id`),
  ADD KEY `appointment_id` (`appointment_id`),
  ADD KEY `patient_id` (`patient_id`),
  ADD KEY `service_id` (`service_id`);

--
-- Indexes for table `finished_appointments`
--
ALTER TABLE `finished_appointments`
  ADD PRIMARY KEY (`finished_id`),
  ADD KEY `patient_id` (`patient_id`),
  ADD KEY `service_id` (`service_id`);

--
-- Indexes for table `medical_history`
--
ALTER TABLE `medical_history`
  ADD PRIMARY KEY (`history_id`),
  ADD KEY `patient_id` (`patient_id`);

--
-- Indexes for table `patients`
--
ALTER TABLE `patients`
  ADD PRIMARY KEY (`patient_id`);

--
-- Indexes for table `secretary_accounts`
--
ALTER TABLE `secretary_accounts`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Indexes for table `services`
--
ALTER TABLE `services`
  ADD PRIMARY KEY (`service_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `appointments`
--
ALTER TABLE `appointments`
  MODIFY `appointment_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=22;

--
-- AUTO_INCREMENT for table `cancelled_appointments`
--
ALTER TABLE `cancelled_appointments`
  MODIFY `cancelled_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT for table `finished_appointments`
--
ALTER TABLE `finished_appointments`
  MODIFY `finished_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `medical_history`
--
ALTER TABLE `medical_history`
  MODIFY `history_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;

--
-- AUTO_INCREMENT for table `patients`
--
ALTER TABLE `patients`
  MODIFY `patient_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=22;

--
-- AUTO_INCREMENT for table `secretary_accounts`
--
ALTER TABLE `secretary_accounts`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT for table `services`
--
ALTER TABLE `services`
  MODIFY `service_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `appointments`
--
ALTER TABLE `appointments`
  ADD CONSTRAINT `appointments_ibfk_1` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`),
  ADD CONSTRAINT `appointments_ibfk_2` FOREIGN KEY (`history_id`) REFERENCES `medical_history` (`history_id`),
  ADD CONSTRAINT `fk_appointments_service` FOREIGN KEY (`service_id`) REFERENCES `services` (`service_id`);

--
-- Constraints for table `cancelled_appointments`
--
ALTER TABLE `cancelled_appointments`
  ADD CONSTRAINT `cancelled_appointments_ibfk_2` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`),
  ADD CONSTRAINT `cancelled_appointments_ibfk_3` FOREIGN KEY (`service_id`) REFERENCES `services` (`service_id`);

--
-- Constraints for table `finished_appointments`
--
ALTER TABLE `finished_appointments`
  ADD CONSTRAINT `finished_appointments_ibfk_1` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`),
  ADD CONSTRAINT `finished_appointments_ibfk_2` FOREIGN KEY (`service_id`) REFERENCES `services` (`service_id`);

--
-- Constraints for table `medical_history`
--
ALTER TABLE `medical_history`
  ADD CONSTRAINT `medical_history_ibfk_1` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
