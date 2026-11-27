# Questions – Answers

**(a) Why is the constructor of `Loan` not public? What could happen if any class could create a loan?**

A loan must be created through `Member.borrow(Copy, LocalDate)`, because that operation checks both business rules: the member has not reached their maximum number of active loans and the copy is available. If arbitrary client code could create a loan, it could bypass these checks, create two simultaneous loans for one copy, exceed a member's limit, or leave the member/copy collections and copy status inconsistent. The constructor therefore has package visibility. This protects it from ordinary callers outside `library.model`; Java does not provide a way for a top-level class to grant private-constructor access to just one unrelated class in the same package, so package visibility is the practical choice here.

**(b) How does your code guarantee the multiplicity 1..* of authors of a book? Which multiplicity cannot be guaranteed by constructors, and how could it be checked?**

The `Book` constructor requires a non-null first author and immediately adds it, so a successfully constructed book always has at least one author. `addAuthor` maintains the association at both ends. The opposite multiplicity—each author being associated with at least one book—cannot be guaranteed when an `Author` is constructed, because authors are created before they necessarily belong to any book. It can be checked when the library/catalogue is finalized, or enforced by a higher-level registration service that does not publish an author until at least one book is linked.

**(c) Why do getters return unmodifiable views?**

They let callers inspect associations without changing the internal collections directly. Otherwise, client code could remove a loan, add an author on only one side, reorder reservations, or otherwise break multiplicities and bidirectional consistency. The model classes remain responsible for updating both ends.

**(d) The diagram has `isLate() : Boolean`, but the code has `isLate(LocalDate today)`. Why? Is the diagram wrong?**

Lateness depends on the date on which the question is asked. Supplying `today` makes the operation deterministic and testable and avoids making the domain object read the system clock. The domain diagram is a simplified conceptual model; the implementation refines its signature by making the required time context explicit. It is not necessarily wrong, but it omits an input needed by this implementation.

**(e) What happens if a student becomes a teacher? Propose another design.**

With the current inheritance model, an existing `StudentMember` object cannot change its runtime class into `TeacherMember`. One must create a new teacher object and migrate the member's identity and related loans/reservations, or replace the object while updating references. A more flexible design is to replace the subclasses with a `Member` class that has a `MemberCategory`/`MembershipType` (or a `LoanPolicy` strategy) field. The category/policy can then change from student to teacher while the same member object and its associations remain intact. The maximum-loan rule is supplied by the category/policy.

**(f) Which associations are bidirectional? What does that cost?**

Member–Loan, Loan–Copy, Member–Reservation, Reservation–Book, Book–Copy and Book–Author are bidirectional in this design. This makes navigation convenient, but it costs extra references/collections and memory, requires every update to keep both ends synchronized, increases implementation and testing complexity, and can create object-reference cycles. Encapsulation methods and unmodifiable collection getters reduce the risk of inconsistent links.
