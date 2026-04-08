package com.mar.page;

import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.html.panel.Panel;

public class TableBodyPage extends Panel {
    public TableBodyPage(String id) {
        super(id);
        Link<Void> link = new Link<>("goTo") {
            @Override
            public void onClick() {
                AppPage page = (AppPage) getPage();
                StartBodyPage secondPanel = new StartBodyPage(id);
                page.setBodyContent(secondPanel);
            }
        };
        add(link);
    }
}
