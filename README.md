UI Issue
Description
Severity
1
Low contrast of feature cards
The Manage Segments and Segment Requests cards are very faint against the background. Card borders and text are difficult to distinguish.
Medium
2
Inconsistent card positioning
The two feature cards are widely separated, creating excessive empty space between them and making the page look unbalanced.
Low
3
Insufficient text contrast
Card descriptions are very light and difficult to read.
Medium
4
Weak card borders/shadows
The boundaries of the cards are barely visible, so they don't clearly appear as clickable elements.
Medium
5
Excessive unused space
A large portion of the screen is unused, while the actual functional options occupy only a small central area.
Low
6
Navigation/header text contrast
"Segment Management" in the page header/breadcrumb area has relatively low contrast.
Low
Screenshot 2 – Manage Segments
#
UI Issue
Description
Severity
7
"Data is not available" message has low visibility
The empty-state icon and message are too faint against the background.
Medium
8
Create button has low contrast
The + Create button at the bottom-right is difficult to notice because of its faint styling.
Medium
9
Pagination controls have poor visibility
"Rows per page: 10" and 0–0 of 0 are very faint and difficult to read.
Medium
10
Table header has low contrast
Column headers such as Segment Code, Description, Actions are not sufficiently prominent.
Medium
11
Excessive empty table area
When there is no data, the table container occupies a very large area, leaving a lot of blank space. A more compact empty-state design would be preferable.
Low
12
Action column remains visible with no data
The Actions column/header is displayed even though there are no records. This can look unnecessary/confusing in the empty state.
Low
        Map<String, Object> body = new HashMap<>();
        body.put("code", "VALIDATION_ERROR");
        body.put("message", "Validation failed.");
        body.put("errors", fieldErrors);

        return ResponseEntity.badRequest().body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(Exception ex) {

        log.error("Unexpected error", ex);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error("INTERNAL_SERVER_ERROR", "Unexpected error occurred."));
    }

    private Map<String, Object> error(String code, String message) {

        Map<String, Object> response = new HashMap<>();
        response.put("code", code);
        response.put("message", message);

        return response;
    }
}
