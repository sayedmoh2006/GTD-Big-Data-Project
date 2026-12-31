Global Terrorism Database (GTD) Analysis Using Hadoop MapReduce

1. Project Overview

This project is about distributed processing and analysis of the Global Terrorism Database (GTD) with Apache Hadoop using MapReduce programming model.

The goal of this project is to use big data technologies to process historical data to obtain counts of yearly incident numbers, incidents by country and yearly number of casualties.

This project was implemented using Oracle VirtualBox with the Cloudera QuickStart environment.

2. Project Objectives

Recognise characteristics of a large dataset and understand the issues related to processing such a dataset.
Prepare and clean the GTD dataset using Python.
Store the cleaned data in Hadoop Distributed File System (HDFS).
Implement MapReduce programs using Java.
Compute counts of yearly incidents and number of casualties.
Find out where the incidents are located.
Analyse results in detail.

3. Dataset

Dataset: Global Terrorism Database (GTD)

Coverage: 1970–2017

Original records: 181,691

The GTD dataset is a repository of information on acts of terrorism that have occurred across the world. Fields used in this analysis are year of the incident, the country where the incident occurred, the region where the country is located, the type of the attack, number of persons killed and number of persons injured.

This repository does not contain the GTD dataset. Users are advised to download the dataset from appropriate source to run the preprocessing script.

4. Technologies Used

Oracle VirtualBox: Virtual machine environment.
Cloudera QuickStart 5.13.0.0 is the Hadoop environment used.
The distributed processing of data is done using Apache Hadoop 2.6.0-cdh5.13.0.
HDFS: Distributed file storage.
Java: MapReduce implementation.
Python: Dataset cleaning and preparation.
Hadoop MapReduce: Distributed data analysis.

5. Project Structure

GTD-Big-Data-Project/
│
├── GTDMapper.java
├── GTDReducer.java
├── GTDDriver.java
│
├── GTDCategoryMapper.java
├── GTDCategoryReducer.java
├── GTDCategoryDriver.java
│
├── clean_gtd.py
├── prepare_gtd_analysis.py
│
└── README.md

6. MapReduce Implementations

6.1 Yearly Casualty Analysis

The first MapReduce script group’s records by year of incident.

It calculates yearly fatalities and injuries using:

GTDMapper.java
GTDReducer.java
GTDDriver.java

6.2 Country-wise and Yearly Incident Analysis

The second MapReduce script can be used to generate count of incidents by country as well as incidents by year.

It uses:

GTDCategoryMapper.java
GTDCategoryReducer.java
GTDCategoryDriver.java

7. Data Preparation

Python scripts were used to prepare the dataset before Hadoop processing.

clean_gtd.py prepares the initial cleaned dataset.
prepare_gtd_analysis.py prepares the expanded analytical dataset.

The preparation process produced 181,691 valid records for the project analysis.

8. Execution Environment

The project was implemented in the Cloudera QuickStart virtual machine.

The main Hadoop environment was:

Hadoop 2.6.0-cdh5.13.0
Java
HDFS
YARN
MapReduce

9. Results and Findings

The MapReduce implementations generated the following analytical results:

181,691: GTD records processed.
205 is the number of countries used in this analysis.
47 is the number of yearly analysis done between 1970 to 2017 except for 1993.

Based on the country analysis Iraq, Pakistan, Afghanistan, India and Colombia have the most number of incidents in the dataset.

Incident counts as well as number of casualties fluctuate significantly over the period of analysis.

10. Limitations

A single Cloudera VM is used for processing rather than a Hadoop cluster.
The completeness and accuracy of results depend on the quality of the raw GTD dataset.
Some casualty counts may be in error due to missing data.
This project implements MapReduce on Hadoop for the given dataset but does not measure the performance on multi node cluster.

11. How to Use This Repository

Java source files and python scripts used for preprocessing can be used for reference purposes to reproduce this work.

To execute the project, users need:

A compatible Hadoop environment.
Java and Python installed.
The GTD dataset had to be obtained separately.
The dataset was pre-processed using the python scripts.
The pre-processed data was transferred to HDFS input directory.
The MapReduce programs in Java were compiled and run on Hadoop.

The input and output directories of HDFS are required to be configured according to the environment.

12. Author

Student: Sayed Mohammed Sayam

Student ID: 24F25985

Module: Programming for Big Data

Project: Individual Mini Project

13. References

Apache Software Foundation. (n.d.). Hadoop. https://hadoop.apache.org/
National Consortium for the Study of Terrorism and Responses to Terrorism. (n.d.). Global Terrorism Database. University of Maryland. https://www.start.umd.edu/data-tools/GTD
