create table form
(
    id          bigint generated always as identity primary key,
    title       varchar(255)             not null,
    description varchar(1000),
    created_at  timestamp with time zone not null
);

create table question
(
    id          bigint generated always as identity primary key,
    form_id     bigint      not null references form (id) on delete cascade,
    question_no integer     not null,
    text        varchar(500) not null,
    category    varchar(16) not null
);

create table question_option
(
    id          bigint generated always as identity primary key,
    question_id bigint       not null references question (id) on delete cascade,
    option_no   integer      not null,
    label       varchar(255) not null
);
