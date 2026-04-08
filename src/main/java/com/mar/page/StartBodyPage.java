package com.mar.page;

import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.html.panel.Panel;

public class StartBodyPage extends Panel {
    public StartBodyPage(String id) {
        super(id);
        Link<Void> link = new Link<>("goTo") {
            @Override
            public void onClick() {
                AppPage page = (AppPage) getPage();
                TableBodyPage secondPanel = new TableBodyPage(id);
                page.setBodyContent(secondPanel);
//                add(new TableBodyPage(id));
            }
        };
        add(link);
//        add(new AjaxLink<Void>("goTo") {
//            @Override
//            public void onClick(AjaxRequestTarget target) {
//                AppPage page = (AppPage) getPage();
//                TableBodyPage secondPanel = new TableBodyPage(id);
//                page.replacePanel(secondPanel, target);
//            }
//        });
    }
}
