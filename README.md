# Test task for SPRIBE
**Author: Oleksandr Pavloshchuk**<br>  
_Started: August 27, 2025_<br>
_Finished: ???_<br>

Look at the comments in code in order to understand my decisions, please.

##### TODO:
1. Return AddPaymentResponse like AddBookingResponse.
2. Mock external payment system, which writes payments into log.
3. Sorting by one field and pagination (LIMIT :limit OFFSET :offset) in list og available units.
4. Deletion of non-payed bookings by schedule (@Schedule).
5. Moving schedule interval and toll percent into configuration and returning is by BusinessContextService.
6. Invoking Swagger.
7. Writing unit tests. Skipping repositories for a while. 
8. Adding Redis support (in separate container).