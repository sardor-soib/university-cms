package ua.foxminded.university_cms.web;

public abstract class BaseController {
    protected static final String REDIRECT_PREFIX = "redirect:";
    protected static final String FORM_SUFFIX = "/form";
    protected static final String LIST_SUFFIX = "/list";

    protected String redirectTo(String path) {
        return REDIRECT_PREFIX + path;
    }

    protected String formView(String entity) {
        return entity + FORM_SUFFIX;
    }

    protected String listView(String entity) {
        return entity + LIST_SUFFIX;
    }
}