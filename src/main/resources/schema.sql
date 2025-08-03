create table Course (
    id          int primary key,
    name        varchar(50) not null,
    description varchar(250),
    credit      int
);

create table Author (
    id          int primary key,
    name        varchar(50) not null,
    email       varchar(50),
    birthdate   date
);

create table Rating (
    id          int primary key,
    number      int not null,
    courseId    int,
    foreign key (courseId) references Course(id)
);

create table Assessment (
    id          int primary key,
    content     varchar(250) not null,
    courseId    int unique,
    foreign key (courseId) references Course(id)
);

create table CourseAuthor (
    courseId    int,
    authorId    int,
    primary key (courseId, authorId),
    foreign key (courseId) references Course(id),
    foreign key (authorId) references Author(id)
);