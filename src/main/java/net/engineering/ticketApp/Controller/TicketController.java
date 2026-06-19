package net.engineering.ticketApp.Controller;

import net.engineering.ticketApp.Entry.Ticket;
import net.engineering.ticketApp.Service.TicketService;
import net.engineering.ticketApp.dto.TicketRequest;
import net.engineering.ticketApp.dto.TicketUpdateRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {
    private final TicketService ticketService;
    public TicketController(TicketService ticketService){
        this.ticketService = ticketService;
    }
    //Create
    @PostMapping
    public Ticket create(@RequestBody TicketRequest request){
        return ticketService.createTicket(request);
    }
    // Get All
    @GetMapping
    public List<Ticket> getAll(){
        return ticketService.getAllTickets();
    }
    //Get by ID
    @GetMapping("/{id}")
    public Ticket getById(@PathVariable String id){
        return ticketService.getTicketById(id);
    }
    // Update
    @PutMapping("/{id}")
    public Ticket update(@PathVariable String id, @RequestBody TicketUpdateRequest request){
        return ticketService.updateTicket(id, request);
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id){
        return ticketService.deleteTicket(id);

    }



}
