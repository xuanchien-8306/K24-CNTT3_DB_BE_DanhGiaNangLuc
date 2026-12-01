-- I3. Danh sách vé đã huỷ (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;

select b.booking_id, c.full_name, c.email, m.title, b.created_at
from bookings b
join customers c on b.customer_id = c.customer_id
join showtimes s on b.showtime_id = s.showtime_id
join movies m on s.movie_id = m.movie_id
where b.status = 'CANCELLED'
order by b.created_at desc;