-- I2. Suất chiếu giá từ 90.000 đến 110.000 còn ghế (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;

select m.title, r.room_name, s.start_time, s.price
from showtimes s
join movies m on s.movie_id = m.movie_id
join rooms r on s.room_id = r.room_id
where s.price between 90000 and 110000 and s.seats_available > 0
order by s.price desc, s.start_time asc;