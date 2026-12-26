# DesignPatternsLab

<p align="center">
  <a href="https://github.com/Huaxiyao/DesignPatternsLab/actions/workflows/ci.yml">
    <img src="https://github.com/Huaxiyao/DesignPatternsLab/actions/workflows/ci.yml/badge.svg" alt="CI" />
  </a>
  <img src="https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white" alt="Java 17+" />
  <a href="./LICENSE">
    <img src="https://img.shields.io/badge/License-MIT-orange" alt="License: MIT" />
  </a>
</p>

> Java 经典设计模式实践项目：围绕三个具象工程业务场景，完整演示面向对象建模、接口抽象与设计模式解耦。

---

## 实验总览

| 目录 | 设计模式 | 业务场景 | 解决的核心问题 | 入口类 |
| :--- | :--- | :--- | :--- | :--- |
| `src/exp1` | **抽象工厂模式（Abstract Factory）** | 极地 / 深海科考站生态舱成套装备装配 | 保证同一环境下能源核心与环境传感器成套匹配，解耦客户端与具体设备家族 | `exp1.AbstractFactoryDemo` |
| `src/exp2` | **适配器模式（Adapter）** | 智慧农业温室中控台接入老旧 Modbus 气象站 | 在不修改遗留硬件协议的前提下，使旧设备与原生数字传感器遵循统一遥测接口 | `exp2.AdapterDemo` |
| `src/exp3` | **策略模式（Strategy）** | 城市无人机应急物流航线规划 | 将节能、安全绕行、加急直飞等路由算法封装为可互换策略，支持强风等突发状况下运行时动态切换 | `exp3.StrategyDemo` |

---

## 模式结构速览

```mermaid
flowchart TB
    subgraph Exp1["exp1 · 抽象工厂 (Abstract Factory)"]
        A1["StationAssembler"] --> A2["StationEquipmentFactory"]
        A2 --> A3["PolarStationFactory"]
        A2 --> A4["DeepSeaStationFactory"]
        A3 --> A5["EnergyCore / EnvSensor"]
        A4 --> A5
    end

    subgraph Exp2["exp2 · 适配器 (Adapter)"]
        B1["GreenhouseControlCenter"] --> B2["GreenhouseTelemetryTarget"]
        B2 --> B3["NativeDigitalClimateSensor"]
        B2 --> B4["ModbusWeatherAdapter"]
        B4 --> B5["LegacyModbusWeatherStation"]
    end

    subgraph Exp3["exp3 · 策略 (Strategy)"]
        C1["DroneMissionPlanner"] --> C2["FlightRoutingStrategy"]
        C2 --> C3["EcoBatterySavingStrategy"]
        C2 --> C4["SafeWeatherDetourStrategy"]
        C2 --> C5["UrgentDirectFlightStrategy"]
    end
```

---

## 编译与运行

环境要求：**JDK 17+**（纯标准库，无外部依赖）

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/exp1/*.java src/exp2/*.java src/exp3/*.java

# 依次运行三个设计模式演示
java -cp out exp1.AbstractFactoryDemo
java -cp out exp2.AdapterDemo
java -cp out exp3.StrategyDemo
```

> 本仓库已配置 GitHub Actions CI，每次推送均自动在 JDK 17 下完成编译与三个 Demo 入口类的端到端运行验证。

## 开源许可

本项目采用 [MIT License](./LICENSE) 开源。
