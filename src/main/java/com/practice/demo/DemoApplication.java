package com.practice.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

//import com.practice.demo.component.Car;

@SpringBootApplication
@EnableJpaAuditing
public class DemoApplication {

	// @SpringBootApplication is combination of these :
	// @SpringBootConfiguration : Identifies the class as a Spring Boot
	// configuration class. It builds on @Configuration
	// @EnableAutoConfiguration : Automatically configures Spring components based
	// on dependencies, configuration and existing beans.
	// @ComponentScan : Discovers Spring components in the configured packages.

//	@SpringBootConfiguration is a specialized form of @Configuration
//	It identifies the primary configuration class of a Spring Boot application.
//	Because @SpringBootApplication includes it, you can directly define @Bean methods inside your main class.

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(DemoApplication.class, args);
//		System.out.println(context);
//		System.out.println(context.getBeanDefinitionCount());
//		System.out.println(context.getApplicationName());
//		System.out.println(context.isActive());

//		Car car = context.getBean(Car.class);
//		System.out.println(car.drive());
//		System.out.println(Car.class);
		
		
		
		

	}
}

//using Component : 
//What happened internally?
//1
//Spring discovers PetrolEngine and Car
//
//Through component scanning.
//2
//Spring identifies Car's dependency
//
//The constructor requires an Engine.
//3
//Spring resolves the implementation
//PetrolEngine implements Engine.
//4
//Spring creates and injects the objects
//PetrolEngine is supplied to Car's constructor.
//5
//Car bean is ready
//You retrieve it from the application context.

//final keyword canot be applied on the Autowired keyword  & also unit testing becomes hardeer 
//Spring creates the OrderService object using its constructor.
//The orderRepository field initially has a null value.
//Spring uses reflection to inject the dependency.

//ways of injecting : 
//	1.Constructor Injecting:
//
//	@Component
//	class Engine {
//		public void start() {
//			System.out.println("Engine started");
//		}
//	}
//	@Component
//	class Car {
//		private final Engine engine;
//		// Constructor
//		public Car(Engine engine) {
//			this.engine = engine;
//		}
//		public void drive() {
//			engine.start();
//		}
//}
//Constructor Injection : 
//Spring injects
//the dependency
//through the
//class constructor.

//2.Setter Injection
//Spring injects the dependency through a setter method

//@Component
//class Car {
//    private Engine engine;
//    @Autowired
//    public void setEngine(Engine engine) {
//        this.engine = engine;
//    }
//    public void drive() {
//        engine.start();
//    }
//}

//How it works:
//    Spring creates the Car object.
//    Spring creates or finds the Engine bean.
//    Spring calls setEngine() automatically.
//    The Engine object is assigned to the engine variable.
//Real-life meaning: First create a car, then install its engine.

//3. Field Injection
//Spring injects the dependency directly into the variable using @Autowired.

//@Component
//class Car {
//
//    @Autowired
//    private Engine engine;
//
//    public void drive() {
//        engine.start();
//    }
//}
//How it works:
//    Spring creates the Car object.
//    Sring finds the Engine bean.
//    Spring directly injects it into the engine field using reflection.

//Spring takes responsibility for creating and connecting these objects.
//This transfer of control from your application code to the framework is called Inversion of Control.

//	Remember for MCQs
//	- IoC is a principle.
//	- DI is a technique.
//	- Spring implements IoC using DI.
//	- DI can be performed without Spring.
//	- An interface alone does not guarantee loose coupling.

//What is an IoC Container?
//The IoC container is the core component of Spring responsible for managing beans.
//
//Think of it as an object manager.
//
//It handles:
//1. Reading configuration
//2. Discovering bean definitions
//3. Creating objects
//4. Resolving dependencies
//5. Injecting dependencies
//6. Initializing beans
//7. Managing bean scopes
//8. Handling destruction callbacks where applicable

//Types of IOC containers  :
//	
//1. BeanFactory is the basic IoC container interface provided by Spring
//It provides:
//    Creating beans.
//managing beans.
//    Dependency Injection.
//    Retrieving beans from the container.
//    Typically lazy initialization of singleton beans.

//eg : 
//@Configuration
//public class AppConfig {
//    @Bean
//    public Car car() {
//        return new Car();
//    }
//}

//ApplicationContext context =new AnnotationConfigApplicationContext(AppConfig.class);
//Car car = context.getBean(Car.class);
//car.drive();

//2 . ApplicationContext
//ApplicationContext is an advanced IoC container interface.
//It extends BeanFactory and provides additional features

//it supports  : 
//	Dependency Injection: Injects dependencies between beans.
//	Application Events: Allows beans to publish and listen to events.
//	Inernationalization: Supports multiple languages.
//	Resource Loading: Reads files from classpath, filesystem, etc.
//	BeanPostProcessor registration: Automatically detects and registers certain container extension components.

//EG: 
//	ApplicationContext creates and manages beans.
//	It finds the Car and Engine components.
//	It injects Engine into Car.
//	It manages their lifecycle.

//What is eager initialization?
//Normally, ApplicationContext creates non-lazy singleton beans when the container starts.
//When the AppicationContext starts, Spring normally creates the Car bean even if nobody has requested it yet.
//This is called Eager Initialization.

//BeanFactory a class or interface ? interface ,
//		same for ApplicationContext,
//
//		What is a Spring Bean?
//				A Spring Bean is simply a Java object that is created and managed by the Spring IoC Container.
//				The important word here is managed.
//				Managed means Spring takes responsibility for:
//				    Creating the object.
//				    Injecting its dependencies.
//				    Managing its lifecycle.
//				    Destroying it when the container shuts down (where applicable

//What does @Component mean?
//It tells Spring:
//"Hey Spring, discover this class during component scanning and register it as a bean."

//	Spring discovers the Employee class.
//	Sprng registers its bean definition.
//	Spring creates an Employee object.
//	Spring manages that object.
//	We retrieve it using getBean().

//Important distinction:
//Consider this code:

// code 1
//@Component
//class Employee {
//}
//// Normal Java object
//Employee e1 = new Employee();
//// Spring-managed object
//Employee e2 = context.getBean(Employee.class);
//
//
//Let's compare:
//Object e1 
//Created/retrieved by new Employee()
//Managed by Spring? No
//
//
//
//Object e2
//Created/retrieved by new : context.getBean()
//Managed by Spring : Yes
//
//Why?
//Even though both objects belong to the same Employee class, their creation and management are different.
//    e1 iscreated by your application.
//    e2 is created and managed by Spring.
//One important point: @Component doesn't automatically convert every object of that class into a Spring Bean. It tells Spring to register a bean definition when component scanning discovers it. Objects manually created with new are not automatically managed by Spring

//Can we create Spring Beans without @Component
//
//For example, using @Bean:
//	
//@Configuration
//class AppConfig {
//    @Bean
//    public Employee employee() {
//        return new Employee();
//    }
//}
//Here:
//    @Configuration tells Spring this class contains configuration.
//    @Bean tells Spring to register the returned object as a bean.
//    Spring manages the returned Employee object.
//
//    
//Every Spring Bean is an object, but every Java object is not a Spring Bean.   
//    
//A Spring Bean is an object that is instantiated, assembled, and managed by the Spring IoC Container. Spring manages its lifecycle and dependencies. We can create beans using annotations like @Component, @Service, or through @Bean methods inside configuration classes

//Difference between a Component and a Bean : 
//Component : 
//	applied to a class 
//	Automatically discovered through component scanning
//	spring creates the object 
//	Default bean name comes from class name
//	
//bean : 
//	to a method 
//	Explicitly registered through configuration
//	You write the object creation logic
//	Useful for third-party classes
//	Default bean name comes from method name
//
//Real World EG :
//	Suppose you are using a third-party Java library called 
//	ModelMapper.
//	ModelMapper helps convert one Java object into another.
//	
//	Like this : 
//	EmployeeDTO dto = modelMapper.map(employee, EmployeeDTO.class);
//
//	
//then 
//
//Can you do this?
//
//@Component
//public class ModelMapper {
//}
//No, because ModelMapper is an external library class. You generally don't modify its source code to add Spring annotations.
//	
//
//So how can we register it as a Spring bean?
//We use @Bean
//	
//impl : 
//	@Configuration
//	public class AppConfig {
//	    @Bean
//	    public ModelMapper modelMapper() {
//	        return new ModelMapper();
//	    }
//	}
//We create the object using new, but Spring registers and manages it.

//Service tells Spring to discover and manage EmployeeService.
//ModelMapper is already registered as a bean using @Bean.
//Spring sees that the constructor requires a ModelMapper.
//Spring searches its IoC container for a matching ModelMapper bean.
//Spring injects that object into the constructor

//Stereotype annotations ....
//Controller layer – receives HTTP requests.
//Service layer – contains business logic.
//Repository layer – communicates with the database

//All these annotations help Spring identify classes as Spring-managed components.

//When do we use @Component?
//When a class needs to be managed by Spring but does not clearly belong to a specific application layer.

//@Service – Business Logic Layer
//@Service
//public class EmployeeServiceImpl {}

//@Repository : Database Layer

//What is exception translation?
//Suppose your database operation fails.
//The database technology might throw a persistence-specific exception.
//Different persistence technologies can have different exception types.
//Spring provides a mechanism called Exception Translation
//
//It can translate persistence-specific exceptions into Spring's consistent DataAccessException hierarchy.
//Persistence Exception Translation is a Spring feature that converts database-specific exceptions into Spring's standard exception hierarchy.

//For example:
//    MySQL might throw a MySQL-specific exception.
//    Hibernate might throw a Hibernate-specific exception.
//    JPA might throw a JPA-specific exception.
//Spring provides a common exception hierarchy so that your application doesn't need to handle every database technology's exceptions separately

//is autowired compulsory always ?  -> NO 

//Case 1: Single constructor (Without @Autowired
//		@Service
//		public class EmployeeServiceImpl {
//		    private final EmployeeDAO employeeDAO;
//		    public EmployeeServiceImpl(EmployeeDAO employeeDAO) {
//		        this.employeeDAO = employeeDAO;
//		    }
//		}

//Because Spring automatically uses the only constructor when a Spring-managed class has exactly one constructor.

///PRocess : 
//Spring discovers EmployeeServiceImpl.
//Spring sees that it has one constructor.
//The constructor requires EmployeeDAO.
//Spring searches for a matching EmployeeDAO bean.
//It fins EmployeeDAOImpl.
//Spring passes that bean into the constructor.

//Why is constructor injection preferred?
//	    Dependencies are clearly visible.
//	    You can use final variables.
//	    Required dependencies cannot be forgotten during normal construction.
//	    Easier to write unit tests.
//	    Avoids field injection.

//Case 2: Field injection (Autowired required
//
//eg :includes defining the @Autowired
///keyword on the method name 

//@Service
//public class EmployeeServiceImpl {
//    @Autowired
//    private EmployeeDAO employeeDAO;
//    public String getEmployee() {
//        return employeeDAO.getName();
//    }
//}

//Case 3: Multiple constructors
/// then use autowired only for that constructor
/// which should be invoked to initialize among 
/// ,many constructors to let spring know whic to invoke
/// 

//@Controller – Web Layer
//@RestController  -REST API Development

//EG: We want to return employee information as JSON

//@RestController
//public class EmployeeController {
//	@GetMapping("/employees")
//	public String getEmployees() {
//		return "EmpDetails";
//	}

//spring automatically converts java objs to 
//json using jackson

//Can we use @Component instead of @Service?
// yes
//Both can register a class as a Spring Bean
//It works.
//But using @Service communicates that the class belongs to the business logic layer.

//Can we use @Component instead of @Repository
//Yes, for basic bean registration.
//However, @Component does not carry the repository-specific stereotype that Spring's persistence exception translation infrastructure uses to identify repository components.
//Therefore, prefer @Repository for persistence classes

//Can we use @Component instead of @Controller?
//Yes, for bean registration, but it will not automatically register the class as an MVC controller.
//Spring MVC needs @Controller or @RestController to identify it as a controller.

//MCQ : 
//Which annotation helps select a specific bean
//@Qualifier

//What happens if two beans implement the same interface and no selection rule exists
//Spring reports NoUniqueBeanDefinitionException

//What happens if we declare an ordinary field without @Autowired or another injection mechanism?
//null 

//What happens when multiple beans implement the same interface? Which one should Spring inject

//Suppose we are developing an application that supports two payment methods:
//    UPI Payment
//    Card Payment
//First, we create an interface
//Now we create two implementations

//What happens when Spring starts?
//
//Spring discovers both classes because they have @Component.
//
//It creates two Spring Beans
//Now consider our service
//It searches for beans compatible with the Payment interface
//therefore it throws NoUniqueBeanDefinitionException

//solution 1 : using @Primary 
//@Component
//@Primary
//public class UpiPayment implements Payment {
//    public void pay() {
//        System.out.println("UPI Payment");
//    }
//}

//it tells  :If multiple beans match a dependency, prefer this bean when selecting a single bean

//Important: @Primary does not remove CardPayment 
//from the Spring container. Both beans still exist.
//It only establishes a preference when selecting one bean.

//Solution 2: Using @Qualifier
//Now imagine a different requirement.
//We want OrderService to use CardPayment instead of UpiPayment.

//@Service
//public class OrderService {
//    @Autowired
//    @Qualifier("cardPayment")
//    private Payment payment;
//}

//Understandig the default bean names : 

//Whenever we use @Component without explicitly specifying a name, Spring generally generates 
//the default bean name from the class name.

//eg : classname is EmployeeServiceImpl
//then bean name is employeeServiceImpl

//But if the first two letters are uppercase, Spring preserves the capitalization

//For example:
//URLService → URLService

//Can we explicitly specify a bean name
//Yes
//like this @Component("upi")

//Tricky Assessment Questions
//Q1. What is the output
//
//@Component
//class Student {
//}
//
//Student s1 = context.getBean(Student.class);
//Student s2 = context.getBean(Student.class);
//System.out.println(s1 == s2);

//answer : true 

//The default Spring bean scope is singleton. Both references point to the same bean 
//instance within the same container and bean definition

//Spring creates only one instance of a particular bean definition per IoC container and reuses 
//that same instance whenever the bean is requested.

//imp rule related to @Component : 
//@Component tells Spring to manage an object created through its container.
//It does NOT mean every object created from that class automatically becomes Spring-managed.

//Q 2: 
//Student s1 = new Student();
//Student s2 = context.getBean(Student.class);
//System.out.println(s1 == s2);

//Answer — false
//One object is manually created, and the other is managed by Spring.

//Can Spring inject dependencies into private fields?
//Answer — Yes.
//Spring can use reflection to perform field injection

//Spring is the core Java framework that 
//provides features like IoC, DI, MVC, ORM, 
//and AOP, but it usually requires more manual 
//configuration and dependency management. Spring 
//Boot is built on top of the Spring Framework and
//simplifies application development by providing starter
//dependencies, auto-configuration, and embedded servers.
//It reduces boilerplate configuration and allows developers 
//to create and run Spring applications quickly without 
//requiring a separately installed server. Spring Boot
//still uses all the major Spring modules; it simply
//makes them easier to configure and use.

//Maven and Starter Dependencies
//Java project management and build automation tool

//- Downloading dependencies
//- Managing dependency versions
//- Compiling source code
//- Running tests
//- Packaging applications
//- Managing build lifecycle

//POM stands for Project Object Model

//understanding a dependency : 
//<dependency>
//<groupId>org.springframework.boot</groupId>
//<artifactId>spring-boot-starter-data-jpa</artifactId>
//</dependency>

//groupId:Organization or group identifier
//artifactId	Library or module identifier
//version	Dependency version
//scope	When the dependency is available

//What is a Starter Dependency?
//A starter is a convenient dependency that brings together related libraries for a particular functionality.

//we can add : 
//<dependency>
//<groupId>org.springframework.boot</groupId>
//<artifactId>spring-boot-starter-data-jpa</artifactId>
//</dependency>

//This brings in related dependencies such as:
//- Spring Data JPA
//- Spring ORM
//- Hibernate
//- Jakarta Persistence API
//- Spring JDBC
//- Connection pooling support
//
//This happens through transitive dependencies

//Understanding bean : 
//constructor-style dependency injection, but through @Bean method parameters.

//EG: 
//@Configuration
//public class AppConfig {
//    @Bean
//    public Engine engine() {
//        return new Engine();
//    }
//    @Bean
//    public Car car(Engine engine) {
//        return new Car(engine);
//    }
//}

//Logic  : 
//Spring sees the Engine parameter and automatically looks for a matching bean in its container.
//It finds the Engine bean and passes it to the method.
//Conceptually, it's equivalent to:
//Engine engine = new Engine();
//Car car = new Car(engine);

//Why don't we need @Autowired?
//Because Spring already knows that parameters of an 
//@Bean method represent dependencies that need to be resolved

//Remember: Component scanning includes subpackages, 
//not sibling or parent packages.

//Solution 1: Move the main class to the root package
//
//
//Solution 2: Specify scanBasePackages
//If you cannot move the main class:
//	@SpringBootApplication(scanBasePackages = "com.infy")
//		public class Application {}
//Now Spring scans com.infy and its subpackages, even though the main class is inside com.infy.main
//
//
//Solution 3: Scan multiple packages
//
//@SpringBootApplication(
//	    scanBasePackages = {
//	        "com.infy",
//	        "com.company"
//	    }
//	)
//public class Application{}
//
//
//Solution 4: Use @ComponentScan explicitly
//@Configuration
//@ComponentScan(basePackages = "com.infy")
//public class AppConfig {
//}
//
//
//Q.Does Spring create beans for every class it finds
//NO
//Why?
//
//Because being inside a scanned package does not automatically make every class a Spring component
//Spring looks for eligible component classes.
//->classes tagged with components 
//
//it creates a regular spring component bean for -> 
//component,service,repository,controller,configation
//
//
//different types of scanning : 
//	
//	1. @ComponentScan
//	Searches for Spring components.
//	Examples:
//	    @Service
//	    @Controller
//	    @Component
//	    @Configuration
//
//
//	    2. @EntityScan
//	    Searches for JPA entity classes.
//	    Examples:
//	        @Entity
//	        Other supported JPA managed entity types.
//
//
//	        @EnableJpaRepositories
//	        Searches for Spring Data JPA repository interfaces.
//	        Exaples:
//	            JpaRepository
//	            CrudRepository    

//When you write: 
//SpringApplication.run(Application.class, args);
//Start my application using this Application class as the primary configuration source

//Remember: Application.class identifies the class. It does not create an instance of Application.
//returns an obect of type : 
//ConfigurableApplicationContext of type ApplicationContext

//The key concept is that SpringApplication.run() is a blocking method during startup.
//That means Java does not move to the next statement until the method returns.

//Question 2. When is a default eager singleton bean normally created?
//When the application context initializes

//Beans : 

//
//flowchart TD
//    A["Bean Definition Registered"] --> B["Bean Instantiation"]
//    B --> C["Constructor Execution"]
//    C --> D["Dependency Injection"]
//    D --> E["Aware Callbacks"]
//    E --> F["BeanPostProcessor Before Initialization"]
//    F --> G["@PostConstruct"]
//    G --> H["afterPropertiesSet()"]
//    H --> I["Custom initMethod"]
//    I --> J["BeanPostProcessor After Initialization"]
//    J --> K["Bean Ready for Use"]
//    K --> L["Context Shutdown"]
//    L --> M["@PreDestroy"]
//    M --> N["DisposableBean.destroy()"]
//    N --> O["Custom destroyMethod"]
//
//
//    		Instantiation
//    		
//
//    		Spring creates the object.
//
//    		2. Constructor
//    			
//
//    		Constructor executes.
//
//    		3. Dependency injection
//    			
//
//    		Spring injects required dependencies.
//
//    		4. Aware callbacks
//    			
//
//    		Spring provides container-related information.
//
//    		5. Before initialization
//    			
//
//    		BeanPostProcessor executes before initialization callbacks.
//
//    		6. Initialization
//    			
//
//    		@PostConstruct, afterPropertiesSet(), custom init method.
//
//    		7. After initialization
//    			
//
//    		BeanPostProcessor executes after initialization callbacks.
//
//    		8. Ready
//    			
//
//    		Bean can be used.
//
//    		9. Destruction
//    			
//
//    		Destruction callbacks execute during context shutdown

//EG :of constructor bs @PostConstruct

//@Component
//class Engine {
//    public Engine() {
//        System.out.println("Engine Constructor");
//    }
//}
//@Component
//class Car {
//    @Autowired
//    private Engine engine;
//    public Car() {
//        System.out.println(
//            "Constructor: " + (engine == null));
//    }
//    @PostConstruct
//    public void initialize() {
//        System.out.println(
//            "PostConstruct: " + (engine == null));
//    }
//}

//EG: predict the output : 
//@Component
//public class Employee {
//
//    public Employee() {
//        System.out.println("Constructor");
//    }
//
//    @PostConstruct
//    public void initialize() {
//        System.out.println("PostConstruct");
//    }
//
//    public void work() {
//        System.out.println("Working");
//    }
//
//    @PreDestroy
//    public void destroy() {
//        System.out.println("PreDestroy");
//    }
//}
//
//Main.class
//@SpringBootApplication
//public class Application {
//
//    public static void main(String[] args) {
//
//        ConfigurableApplicationContext context =
//                SpringApplication.run(Application.class, args);
//
//        Employee employee =
//                context.getBean(Employee.class);
//
//        employee.work();
//
//        context.close();
//    }
//}

//otput : 
//Constructor
//PostConstruct
//Working
//PreDestroy

//Remember: @PostConstruct executes once per bean initialization, 
//not once for every constructor declared in the class.

//constrctor chaining  
//@Component
//class Student {
//
//    public Student() {
//
//        this(10);
//
//        System.out.println("Default");
//    }
//
//    public Student(int id) {
//
//        System.out.println("Parameterized");
//    }
//
//    @PostConstruct
//    public void init() {
//
//        System.out.println("Initialized");
//    }
//}

///output 
/// Parameterized
//Default
//Initialized

//Memorize this order
//
//Initialization order
//    Constructor
//    @PostConstruct
//    afterPropertiesSet()
//    Custom initMethod
//
//Destruction order
//    @PreDestroy
//    DisposableBean.destroy()
//    Custom destroyMethod

//EG : custom init and destroy method : 
//public class Employee
//implements InitializingBean, DisposableBean {
//
//public Employee() {
//System.out.println("1. Constructor");
//} 
//@PostConstruct
//public void initialize() {
//System.out.println("2. PostConstruct");
//} 
//@Override
//public void afterPropertiesSet() {
//System.out.println("3. afterPropertiesSet");
//} 
//public void customInit() {
//System.out.println("4. Custom Init");
//}
//@PreDestroy
//public void cleanup() {
//System.out.println("5. PreDestroy");
//}
//@Override
//public void destroy() {
//System.out.println("6. Destroy");
//}
//public void customDestroy() {
//System.out.println("7. Custom Destroy");
//}
//}
//Confiuration 

//@Configuration
//public class AppConfig {
//    @Bean(
//        initMethod = "customInit",
//        destroyMethod = "customDestroy"
//    )
//    public Employee employee() {
//        return new Employee();
//    }
//}

//Does constructor execute before field injection?Yes
//Is field injection available inside constructor -> no
//Does @PostConstruct execute after dependency injection? -> yes
//Does @PostConstruct execute after every constructor?-> no
//Does @PreDestroy execute when context closes?
//->Yes, for managed beans with destruction callbacks
//
//Does @PostConstruct execute only once per initialization? -> yes
//Does Spring call all declared constructor -> no 

//Bean scopes 
//singleton 
//propotype - new instance for every container request
//request -> one per http request
///session -> on per http session 
/// //appicaiton -> per service context
/// websocke t--> per webscoket session 

//eg : singleton 
//@Component
//@Scope("singleton")
//class Student {
//
//    public Student() {
//        System.out.println("Created");
//    }
//}

//eg : 
///Student s2 = context.getBean(Student.class);
//Student s3 = context.getBean(Student.class);
//System.out.println(s1 == s2);//true

//Singleton is the default scope in Spring.
//Spring Singleton means one instance per bean definition per Spring container

//eg " 
//@Configuration
//class AppConfig {
//
//    @Bean
//    public Student student1() {
//        return new Student();
//    }
//
//    @Bean
//    public Student student2() {
//        return new Student();
//    }
//}
//
//Student s1 =
//context.getBean("student1", Student.class);
//
//Student s2 =
//context.getBean("student2", Student.class);
//
//System.out.println(s1 == s2); /false 

//prototype scope : 
//Every time the Spring container is asked for a prototype bean, it creates a new object.

//eg : 
//	@Component
//	@Scope("prototype")
//	class Student {
//
//	    public Student() {
//	        System.out.println("Created");
//	    }
//	}
//
//Student s1 = context.getBean(Student.class);
//
//Student s2 = context.getBean(Student.class);
//
//Student s3 = context.getBean(Student.class);
//
//System.out.println(s1 == s2); false 
//System.out.println(s2 == s3); false 
//
////Spring does not automatically track prototype beans for destruction callbacks
//
//eg : 
//	@Component
//	@Scope("prototype")
//	class Employee {
//
//	    public Employee() {
//	        System.out.println("Constructor");
//	    }
//
//	    @PostConstruct
//	    public void init() {
//	        System.out.println("Initialized");
//	    }
//
//	    @PreDestroy
//	    public void destroy() {
//	        System.out.println("Destroyed");
//	    }
//	}
//
//eg: 
//	context.getBean(Employee.class);
//	context.getBean(Employee.class);
//	context.close();
//	
//
//	otuput : 
//		Constructor
//		Initialized
//		Constructor
//		Initialized
//
//
//		Why doesn't @PreDestroy execute for Prototype beans?
//		Because Spring manages prototype beans differently from singleton beans.
//		For prototype beans:
//		Spring performs:
//		    Object creation.
//		    Dependency injection.
//		    Initialization callbacks.
//
//		    Spring does not automatically track prototype beans for destruction callbacks
//		    That means Spring doesn't automatically call @PreDestroy when the application context closes.
//		    The caller becomes responsible for cleaning up resources held by the prototype bean when necessary
//
//
//
//Request Scope : 
//	One bean instance per HTTP request
//	EG: 
//		@Component
//		@RequestScope
//		class RequestData {
//
//		    public RequestData() {
//		        System.out.println("Created");
//		    }
//		}
//	
//	Session Scope
//	One bean instance per HTTP session.
//	@Component
//	@SessionScope
//	class ShoppingCart {
//
//	    private List<String> products =
//	        new ArrayList<>();
//	}
//
//
//	//What happens when a Prototype bean is injected into a Singleton bean
//	Will Spring create a new Prototype object every time we access the Singleton?
//	The answer is NO, when using ordinary direct dependency injection.
//
//	eG : 
//		@Component
//		@Scope("prototype")
//		class Engine {
//
//		    public Engine() {
//		        System.out.println("Engine Created");
//		    }
//		}
//		//Engine has Prototype scope.
//	That means every time Spring's container is asked for an Engine bean, it creates a new object.
//
//	car class //Car has Singleton scope because Singleton is the default
//	@Component
//	class Car {
//
//	    @Autowired
//	    private Engine engine;
//
//	    public Engine getEngine() {
//	        return engine;
//	    }
//	}
//	
//	Car car1 = context.getBean(Car.class);
//
//	Car car2 = context.getBean(Car.class);
//
//	System.out.println(car1 == car2);
//
//	System.out.println(
//	    car1.getEngine() == car2.getEngine()
//	);
//	
//	output : 
//		Engine Created
//		true
//		true
//		
//	//logic :
//		Prototype scope creates a new object whenever Spring's container is requested to create or retrieve that Prototype bean.
//		Here, Spring is not being asked for a new Engine when you call the getter
//	
//		//Both getters return the same Engine reference.
//		Prototype scope does not mean a new object is created every time a Java getter is called.
//		It means a new object is created every time the Spring container is asked for that bean.
//		
//	
//		How to get a new Prototype object every time
//		Spring provides ObjectProvider for this purpose
//		
//		to create new object every time inside singleton , use this :
//			@Component
//			class Car {
//
//			    private final ObjectProvider<Engine> provider;
//
//			    public Car(ObjectProvider<Engine> provider) {
//			        this.provider = provider;
//			    }
//
//			    public Engine getEngine() {
//			        return provider.getObject();
//			    }
//			}
//	
//		
//	parent bean -> prototype , dependency bean -> singleton : 
//		Different parents, shared dependency
//	
//		parent bean -> singleton , dependency bean ->prototype  : 
//		Same parent, same injected dependency
//	
//	
//		
//		
//	@Lazy Initialization
//	Spring delays creating a bean until that bean is first required
//	By default, Spring eagerly initializes ordinary non-lazy singleton beans when the ApplicationContext is created.
//	
//	Spring uses Eager Initialization by default for ordinary singleton beans
//	so when aplicaiton context is created, it eagerly loads all the beans 
//		
//	
//	//the fix : 
//	@Component
//	@Lazy
//	class Student {
//
//	    public Student() {
//	        System.out.println("Student Created");
//	    }
//	}
//	//Don't create this bean during normal application startup. Create it when someone first requests it
//	
//
//	LAZY Singleton vs lazy prototype
//	Created during normal startup: Both No.
//	First request: Both create an object.
//	Second request: Lazy Singleton returns the same object; Prototype creates a new object.
//	Changes bean scope: Lazy Singleton – No; Prototype – Yes.
//	Automatic destruction: Lazy Singleton – Yes; Prototype – No.
//		
//	
//	Q.Tricky Case: Lazy Dependency Inside Eager Singleton
//	consider eg :
//		//lazy engine 
//		@Component
//		@Lazy
//		class Engine {
//
//		    public Engine() {
//		        System.out.println("Engine Created");
//		    }
//		}
//	
//	//Car is Eager Singleton:
//	@Component
//	class Car {
//	    public Car(Engine engine) {
//	        System.out.println("Car Created");
//	    }
//	}
//	What happens during application startup?
//			Engine Created
//			Car Created
//	
//			Car requires an Engine object to be constructed
//			Car is an Eager Singleton.
//			Spring must create Car during application startup.
//			To create Car, Spring must satisfy its constructor dependency.
//			Therefore, Spring creates Engine immediately.
//	
//			//A Lazy bean can be created early if an eagerly initialized bean directly requires it.
//			
//			
//			//How to Delay the Lazy Dependency
//			//car
//			@Component
//			class Car {
//			    private final Engine engine{
//			    publc Car(@Lazy Engine engine) {
//			        this.engine = engine;
//			        System.out.println("Car Created");
//			    }
//			}
//			    
//			//engine 
//		    @Component
//		    @Lazy
//		    class Engine {
//		        public Engine() {
//		            System.out.println("Engine Created");
//		        }
//		    }   
//			
//		    Now the output during startup is:
//		    	Car Created
//		    
//		    Because Spring injects a lazy proxy instead of immediately creating the actual Engine object.
//		    
//		    Here:
//		        Car receives a proxy representing Engine.
//		        The actual Engine is not created immediately.
//		        When Car first invokes a method on the proxy, Spring resolves the actual Engine.
//		        The Engine object is created at that point.
//		    
//		        The Engine is initialized when its proxy is first used.
//		        (when the method /bean is invoked on it )
//		     
//
//
//		        Global Lazy Initialization
//		        we used @Lazy on individual beans
//		        But what if we want to enable lazy initialization across the entire Spring Boot application?
//		        
//		        using property : (application.properties)
//		        	spring.main.lazy-initialization=true
//		        
//		        
//		        Circular dependency	
//		        //Circular Dependency occurs when two or more Spring beans depend on each other, directly or indirectly, forming a dependency cycle
//		        	
//eg: 
//	EmployeeService needs DepartmentService to get department information.
//	DepartmentService needs EmployeeService to get employee information
//		        
//		        
//	//spring calls bean methods again and again and finally : 
////	BeanCurrentlyInCreationException
//		        
//	
//	Solutions to Circular Dependency
//	
//	Solution 1: Refactor Responsibilities (Best Practice
//	//Why do these two services depend on each other
//	 //We can move their common functionality into another service
//	//seperation of concerns 
//	
//			
//	Solution 2: Use @Lazy Annotation
//	In that case, Spring provides @Lazy to delay resolving one side of the dependency
//	in one component , provide : 
//		@Service
//		class EmployeeService {
//		    private final DepartmentService departmentService;
//		    public EmployeeService(
//		            @Lazy DepartmentService departmentService) {
//		        this.departmentService = departmentService;
//		    }
//		}
//	
//	
//		//ObjectProvider delays dependency retrieval, not necessarily bean creation.
//		
//		
//	//fix using solution 3 to circular dependency : 
//	@Service
//	class EmployeeService {
//	    private final ObjectProvider<DepartmentService> provider;
//	    public EmployeeService(ObjectProvider<DepartmentService> provider) {
//	        this.provider = provider;
//	    }
//	    public void process() {
//	        DepartmentService departmentService = provider.getObject();
//	        departmentService.doWork();
//	    }
//	}
//	
//	Flow :
//		Spring starts creating EmployeeService.
//		It injects ObjectProvider instead of requiring DepartmentService immediately.
//		EmployeeService construction completes.
//		Spring creates DepartmentService.
//		DepartmentService receives the already-created EmployeeService.
//		Later, when process() executes, provider.getObject() retrieves DepartmentService.
//	
//	
//		The behavior depends on the scope of the bean being requested.
//
//			Scenario + getObject() behavior
//	
//			Singleton bean
//			Returns the same instance
//	
//			Prototype bean
//			Creates a new instance
//	
//			Circular dependency
//			Delays dependency retrieval until needed
//
//	
//		Can Setter Injection Solve Circular Dependency
//		Yes! Setter Injection can solve certain circular dependencies between Singleton beans.
//		
//		Consider this example:
//		    EmployeeService depends on DepartmentService.
//		    DepartmentService depends on EmployeeService.
//		
//		
//		    @Service
//		    class EmployeeService {
//		        private DepartmentService departmentService;
//		        @Autowired
//		        public void setDepartmentService(DepartmentService departmentService) {
//		            this.departmentService = departmentService;
//		        }
//		    }
//			
//		@Service
//		class DepartmentService {
//		    private EmployeeService employeeService;
//		    @Autowired
//		    public void setEmployeeService(EmployeeService employeeService) {
//		        this.employeeService = employeeService;
//		    }
//		}
//		
//		Spring creates the EmployeeService object.
//		Spring creates the DepartmentService object.
//		Spring injects EmployeeService into DepartmentService.
//		Spring injects DepartmentService into EmployeeService.
//		
//		
//		difference between constructor and setter injection : 
//			Constructor : 
//				Injection happens : During object creation
//				Circular dependency : not supported 
//				dependency required : at construction
//				immutability : suppoprts final fields 
//				
//			Setter injection : 
//				Injection happens After object creation
//				Circular dependency Can be supported
//				dependency required 	After construction
//				immutability : Usually mutable fields

// oObjectProvider gives you more explicit control
// Lazy -> more transparent

// Applicatiton properties
//src/main/resources/application.properties
//server.port=9090
//company.name=Infosys
//company.location=Mysore
//	

// Reading Properties Using @Value
// EG :
//@Component
//class Company {
//
//	@Value("${company.name}")
//	private String name;
//
//	@Value("${company.location}")
//	private String location;
//
//	public void display() {
//		System.out.println(name);.....
//	}
//}


//to give defualt property value : use : 

//@Value("${employee.age:21}")
//private Integer age;


//Case 2: Property does not exist
//if provided the default value , then spring prings 21 


//it can also be initiialized using constructor properites 

//@Component
//class Company {
//    private final String name;
//    public Company(@Value("${company.name}") String name) {
//        this.name = name;
//        System.out.println(name);
//    }
//}

//IMP :
//@Value : Injects the property into the field.
//Field injection happens after the constructor executes.


//Imagine you have 30 employee-related properties.
//You would need 30 different @Value annotations.
//That's where @ConfigurationProperties comes in



//What is @ConfigurationProperties?
//		used to bind multiple related configuration properties into a single Java object.


//EmployeeProperties.java
//@ConfigurationProperties(prefix = "employee") //Find configuration properties starting with 
//employee and bind their values to this Java object."
//public class EmployeeProperties {
//
//    private String name;
//    private Integer age;
//    private Double salary;
//    private String department;
//getters and setter 
//}


//we can use lombok for getters and setters 
//EG : 
//
//@Getter
//@Setter
//@Component
//@ConfigurationProperties(prefix = "employee")
//public class EmployeeProperties {
//    private String name;
//    private Integer age;
//    private Double salary;
//    private String department;
//}


//How do we use this object in another class

//@Service
//@RequiredArgsConstructor
//public class EmployeeService {
//    private final EmployeeProperties properties;
//    public void display() {
//        System.out.println(properties.getName());
//    }
//}

//@RequiredArgsConstructor
//This is a Lombok annotation.
//It automatically generates a constructor for all final fields.




//application.yml
//we generally store application configuration in:
//application.properties
//application.yml or application.yaml
//
//EG: spring.datasource.password=${DB_PASSWORD}

//Spring Boot reads the password from an environment variable named DB_PASSWORD.

//writing same in .yml 

//spring:
//	datasource:
//	    url: jdbc:mysql://localhost:3306/company
//	    username: root
//	    password: ${DB_PASSWORD}



//Spring Profiles
//to run the same Spring Boot application with different 
//configurations depending on the environment


//eg : 
//in applciatoin porperteis 
//spring.profiles.active=dev

//something different in application-dev.properties


//What is @Profile

//eg : 
//@Service
//@Profile("dev")
//class MockPaymentService implements PaymentService {
//
//    public void pay() {
//        System.out.println("Mock Payment");
//    }
//}


//@Profile("dev"): Tells Spring to register this bean 
//only when the dev profile is active.



//setting env ways in spring : 
//option1 : 
//	Option A: System/Shell environment (before running)
//	export DATABASE_URL="jdbc:mysql://localhost:3306/demo"
//	export DATABASE_USER="root"
//	export DATABASE_PASSWORD="rootpassword"
//	./mvnw spring-boot:run
//
//Option C: .env file (create in project root)
//	Create .env file:
//	DATABASE_URL=jdbc:mysql://localhost:3306/demo
//	DATABASE_USER=root
//	DATABASE_PASSWORD=rootpassword
//
//or read direclty in java code : 
//	 Read directly in Java code
//	 @Value("${DATABASE_URL: jdbc:mysql://localhost:3306/demo}")


//maven spring comands : 
//mvn clean install
//mvn clean install -DskipTests (skips tests ) 
//mvn clean compile 
//mvn spring-boot:run

//JPA java persistance layer : 

//Hibernate is the ORM framework, while JPA is the ORM specification.

//JPA (Java Persistence API) defines the rules and standards for ORM in Java
//JPA itself is not an implementation


//Hibernate – ORM Framework
//Hibernate is an actual ORM framework that implements the JPA specification

//in applcaition properties : 
//jpa:
//    hibernate:
//      ddl-auto: create-drop
//    show-sql: true
//    properties:
//      hibernate:
//        dialect: org.hibernate.dialect.MySQLDialect
//        format_sql: true

// ddl-auto -> drops all the tables/db on start 
//if we wnat the data to persist , then use 
// ddl-auto -> update


















 