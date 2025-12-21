dest = classes
srcp = -sourcepath src

# ===== Librairies =====
JUNIT = junit-console.jar
MOCKITO = mockito-core-5.21.0.jar
LIB = lib/byte-buddy-1.14.15.jar:lib/byte-buddy-agent-1.14.15.jar:lib/objenesis-3.3.jar

CLASSPATH_TEST = classes:$(JUNIT):$(MOCKITO):$(LIB)

# ===== Documentation =====
doc :
	javadoc -sourcepath src -subpackages control exception factory simulation station station.event station.listener user user.factory vehicle vehicle.accessory vehicle.accessory.factory vehicle.factory vehicle.state -d docs

# ===== Compilation =====
all : exception accessory state vehicle station user factory control redistribution operator simulation
	javac $(srcp) src/*.java -d $(dest)

exception :
	javac $(srcp) src/exception/*.java -d $(dest)

accessory :
	javac $(srcp) src/vehicle/accessory/*.java -d $(dest)
	javac $(srcp) src/vehicle/accessory/factory/*.java -d $(dest)

state :
	javac $(srcp) src/vehicle/state/*.java -d $(dest)

vehicle :
	javac $(srcp) src/vehicle/*.java -d $(dest)
	javac $(srcp) src/vehicle/factory/*.java -d $(dest)

factory :
	javac $(srcp) src/factory/*.java -d $(dest)

station :
	javac $(srcp) src/station/*.java -d $(dest)

user :
	javac $(srcp) src/user/*.java -d $(dest)
	javac $(srcp) src/user/factory/*.java -d $(dest)

control :
	javac $(srcp) src/control/*.java -d $(dest)

redistribution :
	javac $(srcp) src/control/redistribution/*.java -d $(dest)

operator :
	javac $(srcp) src/control/operator/*.java -d $(dest)

simulation :
	javac $(srcp) src/simulation/*.java -d $(dest)

# ===== Exécution =====
run :
	javac $(srcp) src/Main.java -d $(dest)
	java -classpath classes Main $(ARGS)

# ===== Tests (JUnit + Mockito) =====
test : all
	javac -classpath $(CLASSPATH_TEST) -d $(dest) tests/vehicle/*.java
	javac -classpath $(CLASSPATH_TEST) -d $(dest) tests/vehicle/accessory/*.java
	javac -classpath $(CLASSPATH_TEST) -d $(dest) tests/vehicle/accessory/factory/*.java
	javac -classpath $(CLASSPATH_TEST) -d $(dest) tests/vehicle/factory/*.java
	javac -classpath $(CLASSPATH_TEST) -d $(dest) tests/station/*.java
	javac -classpath $(CLASSPATH_TEST) -d $(dest) tests/control/redistribution/*.java
	javac -classpath $(CLASSPATH_TEST) -d $(dest) tests/control/*.java
	javac -classpath $(CLASSPATH_TEST) -d $(dest) tests/control/operator/*.java
	javac -classpath $(CLASSPATH_TEST) -d $(dest) tests/user/*.java
	javac -classpath $(CLASSPATH_TEST) -d $(dest) tests/user/factory/*.java
	java -jar $(JUNIT) -classpath $(CLASSPATH_TEST) -scan-classpath


# ===== Archive =====
archive.jar :
	jar cvfe jar/archive.jar Main -C classes .

archive :
	java -jar jar/archive.jar $(ARGS)

# ===== Nettoyage =====
clean :
	rm -Rf classes/
	rm -Rf docs/
	rm -Rf jar/
