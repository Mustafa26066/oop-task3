Comparison of Inheritance, Composition, and Aggregation (Lecture 3)

| Feature      | Inheritance          | Composition              | Aggregation             |
|--------------|----------------------|--------------------------|-------------------------|
| Relation     | IS-A                 | IS-PART-OF (owns)        | HAS-A (uses)            |
| Lifecycle    | Subclass tied to     | Strong: part cannot      | Weak: both objects      |
|              | superclass hierarchy | exist without whole      | survive individually    |
| Java syntax  | extends, super,      | private final field,     | object reference passed |
|              | @Override            | created inside owner     | via constructor/setter  |
| Code reuse   | Reuses parent class  | Fixed internal part      | Better for code reuse   |
| Coupling     | Tightest             | Strong                   | Loose                   |
| Example      | Admin is a User      | House owns Room          | Club has Player         |
