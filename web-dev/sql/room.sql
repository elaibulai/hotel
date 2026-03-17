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

 Date: 25/12/2025 16:10:37
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for room
-- ----------------------------
DROP TABLE IF EXISTS `room`;
CREATE TABLE `room`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `room_num` int(11) NOT NULL,
  `room_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `room_floor` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `room_sta` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `room_remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 37 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of room
-- ----------------------------
INSERT INTO `room` VALUES (14, 101, '未来风单人间', '1楼', '可预订', '无');
INSERT INTO `room` VALUES (15, 102, '未来风单人间', '1楼', '已预订', '无');
INSERT INTO `room` VALUES (16, 103, '未来风单人间', '1楼', '已预订', '无');
INSERT INTO `room` VALUES (17, 201, '简约大床房', '2楼', '可预订', '无');
INSERT INTO `room` VALUES (18, 202, '简约大床房', '2楼', '可预订', '无');
INSERT INTO `room` VALUES (19, 301, '标准双人间', '3楼', '可预订', '无');
INSERT INTO `room` VALUES (20, 302, '标准双人间', '3楼', '可预订', '无');
INSERT INTO `room` VALUES (21, 303, '标准双人间', '3楼', '可预订', '无');
INSERT INTO `room` VALUES (22, 304, '标准双人间', '3楼', '可预订', '无');
INSERT INTO `room` VALUES (23, 401, '标准单人间', '4楼', '可预订', '无');
INSERT INTO `room` VALUES (24, 402, '标准单人间', '4楼', '可预订', '无');
INSERT INTO `room` VALUES (25, 403, '标准单人间', '4楼', '可预订', '无');
INSERT INTO `room` VALUES (26, 404, '标准单人间', '4楼', '可预订', '无');
INSERT INTO `room` VALUES (27, 405, '标准单人间', '4楼', '可预订', '无');
INSERT INTO `room` VALUES (28, 406, '标准单人间', '4楼', '可预订', '无');
INSERT INTO `room` VALUES (29, 501, '豪华套房', '5楼', '已预订', '无');
INSERT INTO `room` VALUES (30, 601, '大房间', '6楼', '可预订', '无');
INSERT INTO `room` VALUES (31, 602, '大房间', '6楼', '可预订', '无');
INSERT INTO `room` VALUES (32, 603, '大房间', '6楼', '可预订', '无');
INSERT INTO `room` VALUES (33, 604, '大房间', '6楼', '可预订', '无');
INSERT INTO `room` VALUES (34, 701, '555', '7楼', '可预订', '无');
INSERT INTO `room` VALUES (35, 702, '555', '7楼', '可预订', '无');
INSERT INTO `room` VALUES (36, 703, '555', '7楼', '可预订', '无');

SET FOREIGN_KEY_CHECKS = 1;
