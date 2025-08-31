# Test task for SPRIBE
**Author: Oleksandr Pavloshchuk**<br>  
_Started: August 27, 2025_<br>
_Finished: ???_<br>

Look at the comments in code in order to understand my decisions, please.

##### TODO:
1. 👍️ Mock external payment system, which writes payments into log.
2. 👍️ Sorting by one field and pagination (LIMIT :limit OFFSET :offset) in list og available units.
3. 👍️ Deletion of non-payed bookings by schedule (@Schedule).
4. 👍️ Moving schedule interval and toll percent into configuration and returning is by BusinessContextService (moved to configuration application.yaml)
5. 👍️ Invoking Swagger.
6. Writing unit tests. Skipping repositories for a while. 
7. Adding Redis support (in separate container).