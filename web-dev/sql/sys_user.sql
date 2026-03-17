/*
 Navicat Premium Dump SQL

 Source Server         : 我
 Source Server Type    : MySQL
 Source Server Version : 50724 (5.7.24)
 Source Host           : localhost:3306
 Source Schema         : web-dev

 Target Server Type    : MySQL
 Target Server Version : 50724 (5.7.24)
 File Encoding         : 65001

 Date: 25/12/2025 16:10:43
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `login_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `gender` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `tel` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `age` int(11) NULL DEFAULT NULL,
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `avator` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `create_by` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT NULL,
  `update_by` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `login_name`(`login_name`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, '202301', '123456', '李四', 'M', '1412312424', 18, NULL, 'http://127.0.0.1:8080/pubfile/download/img?fileName=20251207155509238514.webp', 'm16246252425@163.com', NULL, NULL, '2025-10-30 15:54:19', NULL, '2025-12-07 15:55:09');
INSERT INTO `sys_user` VALUES (4, '202305', '123456', 'ak47', 'F', '15372342548', 20, NULL, NULL, NULL, NULL, NULL, '2025-10-30 16:01:17', NULL, '2025-10-30 16:01:17');
INSERT INTO `sys_user` VALUES (3, '202303', '123456', '王五', 'F', NULL, 20, NULL, NULL, NULL, NULL, NULL, '2025-10-30 15:56:25', NULL, '2025-10-30 15:56:25');
INSERT INTO `sys_user` VALUES (5, '202306', '123456', 'ak48', 'F', '15372342548', 20, NULL, NULL, NULL, NULL, NULL, '2025-10-30 16:01:52', NULL, '2025-10-30 16:01:52');
INSERT INTO `sys_user` VALUES (9, '阿雷', '123456', NULL, 'M', '15727082415', 16, NULL, 'http://127.0.0.1:8080/pubfile/download/img?fileName=20251224154628465755.avif', 'm16242521423@163.com', NULL, NULL, '2025-12-02 16:10:54', NULL, '2025-12-24 15:46:29');
INSERT INTO `sys_user` VALUES (7, '阿发', '123456', NULL, NULL, '15152352141', NULL, NULL, NULL, 'm16246252425@163.com', NULL, NULL, '2025-12-01 17:04:52', NULL, '2025-12-01 17:04:52');
INSERT INTO `sys_user` VALUES (8, '阿伟', '123456', NULL, 'F', '15727080387', 18, NULL, NULL, 'm16246252425@163.com', NULL, NULL, '2025-12-02 15:42:50', NULL, '2025-12-02 15:42:50');
INSERT INTO `sys_user` VALUES (10, 'admin', '123456', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '2025-12-04 16:07:41', NULL, '2025-12-04 16:07:41');
INSERT INTO `sys_user` VALUES (12, '大力', '123456', NULL, NULL, '15425215531', NULL, NULL, NULL, 'm15374528738@163.com', NULL, NULL, '2025-12-25 14:53:58', NULL, '2025-12-25 14:53:58');

SET FOREIGN_KEY_CHECKS = 1;
