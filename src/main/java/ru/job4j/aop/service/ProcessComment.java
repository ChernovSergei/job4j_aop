package ru.job4j.aop.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import ru.job4j.aop.model.Comment;

@Component
public class ProcessComment {

    private static final Logger LOG = LoggerFactory.getLogger(ProcessComment.class.getName());

    public void publishingComment(Comment comment) {
        LOG.info("Method had been called: ProcessComment.publishingComment(..)");
        LOG.info("arguments: {}", comment);
        System.out.println("Publish the comment - " + comment.getComment());
    }

    public int deleteComment(int commentId) {
        LOG.info("Method had been called: ProcessComment.deleteComment(..)");
        LOG.info("arguments: {}", commentId);
        System.out.println("Comment deletiong - " + commentId);
        LOG.info("Method had been completed: ProcessComment.deleteComment(..)");
        LOG.info("with result: {}", commentId);
        return commentId;
    }
}
