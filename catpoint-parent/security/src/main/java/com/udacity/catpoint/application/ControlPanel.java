package com.udacity.catpoint.application;

import com.udacity.catpoint.data.ArmingStatus;
import com.udacity.catpoint.data.AlarmStatus;
import com.udacity.catpoint.service.SecurityService;
import com.udacity.catpoint.service.StyleService;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * JPanel containing the buttons to manipulate arming status of the system.
 */
public class ControlPanel extends JPanel implements StatusListener{

    private SecurityService securityService;
    private Map<ArmingStatus, JButton> buttonMap;


    public ControlPanel(SecurityService securityService) {
        super();
        setLayout(new MigLayout());
        this.securityService = securityService;
        this.securityService.addStatusListener(this);
        JLabel panelLabel = new JLabel("System Control");
        panelLabel.setFont(StyleService.HEADING_FONT);

        add(panelLabel, "span 3, wrap");

        buttonMap = Arrays.stream(ArmingStatus.values())
                .collect(Collectors.toMap(status -> status, status -> new JButton(status.getDescription())));

        buttonMap.forEach((k, v) -> {
            v.addActionListener(e -> {
                securityService.setArmingStatus(k);
                SwingUtilities.getWindowAncestor(this).repaint();

                buttonMap.forEach((status, button) -> button.setBackground(status == k ? status.getColor() : null));
            });
        });

        Arrays.stream(ArmingStatus.values()).forEach(status -> add(buttonMap.get(status)));

        ArmingStatus currentStatus = securityService.getArmingStatus();
        buttonMap.get(currentStatus).setBackground(currentStatus.getColor());


    }
    @Override
    public void notify(AlarmStatus status) {
        ArmingStatus currentArmingStatus = securityService.getArmingStatus();
        buttonMap.forEach((statusKey, button) ->
                button.setBackground(statusKey == currentArmingStatus ? statusKey.getColor() : null)
        );
    }

    @Override
    public void catDetected(boolean cat) { /* No-op */ }

    @Override
    public void sensorStatusChanged() { /* No-op */ }
}
