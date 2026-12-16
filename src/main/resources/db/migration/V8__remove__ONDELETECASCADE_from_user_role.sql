ALTER TABLE shop.user_role

    DROP CONSTRAINT user_role_user_id_fkey,

    DROP CONSTRAINT user_role_role_id_fkey;

ALTER TABLE shop.user_role

    ADD CONSTRAINT user_role_user_id_fkey FOREIGN KEY (user_id) REFERENCES shop.users(id),

    ADD CONSTRAINT user_role_role_id_fkey FOREIGN KEY (role_id) REFERENCES shop.roles(id);