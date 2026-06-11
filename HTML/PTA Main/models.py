"""
Definition of models.
"""

from django.db import models

from django.contrib.auth.models import User

#sharing entity

class Item(models.Model):
    item_id = models.CharField(primary_key=True, max_length=10)
    item_name = models.TextField()
    item_description = models.TextField(null=True,default=None, blank=True)
    def __str__(self):
        return str(self.item_id)

class Parent(models.Model):
    name = models.CharField(max_length=255)
    email = models.EmailField()
    phone_number = models.CharField(max_length=20)
    # Assuming a Many-to-Many relationship with Student via an intermediate model
    students = models.ManyToManyField('Student', through='ParentStudent')

class Student(models.Model):
    name = models.CharField(max_length=255)

class ParentStudent(models.Model):
    parent = models.ForeignKey(Parent, on_delete=models.CASCADE)
    student = models.ForeignKey(Student, on_delete=models.CASCADE)

class Teacher(models.Model):
    name = models.CharField(max_length=255)
    email = models.EmailField()
    phone_number = models.CharField(max_length=20)
    subject = models.CharField(max_length=100)

class Event(models.Model):
    name = models.CharField(max_length=255)
    date = models.DateField()
    time = models.TimeField()
    description = models.TextField()
    document = models.ForeignKey('Document', on_delete=models.SET_NULL, null=True)
    # Assuming a Many-to-Many relationship with Meeting via an intermediate model
    meetings = models.ManyToManyField('Meeting', through='EventMeeting')

class Announcement(models.Model):
    title = models.CharField(max_length=255)
    content = models.TextField()
    date = models.DateField()
    event = models.ForeignKey(Event, on_delete=models.CASCADE)

class Meeting(models.Model):
    date = models.DateField()
    time = models.TimeField()
    agenda = models.TextField()

class Document(models.Model):
    type = models.CharField(max_length=100)
    name = models.CharField(max_length=255)
    content = models.TextField()

class Archive(models.Model):
    document = models.OneToOneField(Document, on_delete=models.CASCADE)

class HeadOfPta(models.Model):
    name = models.CharField(max_length=255)
    email = models.EmailField()
    phone_number = models.CharField(max_length=20)

class Activity(models.Model):
    name = models.CharField(max_length=255)
    description = models.TextField()
    date = models.DateField()
    parent = models.ForeignKey(Parent, on_delete=models.CASCADE)
    teacher = models.ForeignKey(Teacher, on_delete=models.CASCADE)

class Admin(models.Model):
    name = models.CharField(max_length=255)
    email = models.EmailField()
    phone_number = models.CharField(max_length=20)

class EventMeeting(models.Model):
    event = models.ForeignKey(Event, on_delete=models.CASCADE)
    meeting = models.ForeignKey(Meeting, on_delete=models.CASCADE)