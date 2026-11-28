create table reply_set
(
    id          bigint generated always as identity primary key,
    question_id bigint not null references question (id)
);

create table reply
(
    id           bigint generated always as identity primary key,
    reply_set_id bigint      not null references reply_set (id) on delete cascade,
    reply_no     integer     not null,
    type         varchar(16) not null,
    text_value   varchar(1000),
    option_id    bigint references question_option (id)
);
