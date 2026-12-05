-- Write your code here:
ALTER TABLE event   ADD FOREIGN KEY fk_user(user_id)
 REFERENCES users(id) ON UPDATE CASCADE ON DELETE SET NULL;