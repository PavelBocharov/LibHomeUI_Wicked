package com.mar.page;

import org.apache.wicket.Component;
import org.apache.wicket.markup.head.CssHeaderItem;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.head.JavaScriptHeaderItem;
import org.apache.wicket.markup.html.WebPage;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.panel.Panel;

public class AppPage extends WebPage {
    public static final String BODY_CONTENT_ID = "contentBody";
    public static final String HEADER_CONTENT_ID = "headerPanel";
    public static final String FOOTER_CONTENT_ID = "footerPanel";
    public static final String MENU_CONTENT_ID = "menuPanel";

    public AppPage() {
        add(new HeaderPanel(HEADER_CONTENT_ID));
        add(new Label("title", "Main app page"));
        add(new StartBodyPage(BODY_CONTENT_ID));
    }

    public void setBodyContent(Panel newPanel) {
        replace(newPanel);
    }

    @Override
    public void renderHead(IHeaderResponse response) {
        super.renderHead(response);
        response.render(CssHeaderItem.forUrl("css/foundation.min.css"));
        response.render(JavaScriptHeaderItem.forUrl("js/vendor/foundation.min.js"));
        response.render(JavaScriptHeaderItem.forUrl("js/vendor/jquery.js"));
    }
}