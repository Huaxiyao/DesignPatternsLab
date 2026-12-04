# DesignPatternsLab

Java 经典设计模式课程实践项目，围绕三个具象业务场景演示面向对象建模与设计模式解耦。

## 实验内容

| 目录 | 设计模式 | 场景说明 | 入口类 |
| :--- | :--- | :--- | :--- |
| `src/exp1` | 抽象工厂模式（Abstract Factory） | 极地与深海科考站生态舱成套装备装配 | `exp1.AbstractFactoryDemo` |
| `src/exp2` | 适配器模式（Adapter） | 智慧农业温室中控台无缝接入老旧 Modbus 气象站与原生数字传感器 | `exp2.AdapterDemo` |
| `src/exp3` | 策略模式（Strategy） | 城市无人机应急物流航线规划与突发强风下的运行时策略切换 | `exp3.StrategyDemo` |

## 编译与运行

需要 JDK 17+（或兼容的 JDK 版本）：

```bash
mkdir out
javac -encoding UTF-8 -d out src/exp1/*.java src/exp2/*.java src/exp3/*.java

java -cp out exp1.AbstractFactoryDemo
java -cp out exp2.AdapterDemo
java -cp out exp3.StrategyDemo
```
